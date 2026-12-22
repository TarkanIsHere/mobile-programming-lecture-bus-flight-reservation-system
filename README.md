# CheaperTransport

CheaperTransport, otobüs ve uçak seferlerini arayıp koltuk ayırtabileceğiniz bir Android uygulamasıdır. Kalkış şehrini, varış şehrini ve tarihi seçerek seferlerin ücretlerini, saatlerini ve yolculuk sürelerini karşılaştırabilirsiniz.

| Sefer arama | Arama sonuçları | Koltuk seçimi |
| :---: | :---: | :---: |
| ![İstanbul–Ankara güzergâhı ve tarih seçimi](docs/screenshots/search.png) | ![Seferin ücreti, saatleri ve koltuk düzeni](docs/screenshots/results.png) | ![Otobüsteki boş ve dolu koltuklar](docs/screenshots/seats.png) |

## Özellikler

- **Hesap** — E-posta ve kullanıcı adıyla kayıt olun, kullanıcı adınız ve parolanızla giriş yapın.
- **Rezervasyon** — Otobüs veya uçak koltuk planında dolu yerleri görün ve boş bir koltuğa dokunarak rezervasyon yapın.
- **Seyahatlerim** — Profilinizden otobüs ve uçak rezervasyonlarınızı ayrı ayrı görüntüleyin veya iptal edin.
- **Yönetim paneli** — Otobüs seferi ve uçuş ekleyin ya da silin.

## Proje yapısı

| Bileşen | Teknolojiler | Görevi |
| --- | --- | --- |
| [Android uygulaması](android/) | Kotlin, Jetpack Compose, Material 3, ViewModel, Retrofit | Ekranlar, kullanıcı etkileşimleri ve API istekleri |
| [REST API](backend/) | Java 17, Spring Boot 4.0.0, Spring Data JPA, MySQL | Hesaplar, sefer arama ve rezervasyon işlemleri |

Arama sonuçları MySQL'de kayıtlı seferlerden gelir. Harici bir bilet sağlayıcısına bağlantı veya ödeme adımı yoktur.

## Yerel kurulum

JDK 17, MySQL, Android Studio ve Android SDK 36 gerekir. İki proje de kendi Gradle Wrapper dosyalarını içerir. Aşağıdaki terminal komutları macOS ve Linux içindir.

### 1. Veritabanını oluşturun

MySQL'de aşağıdaki komutu çalıştırın. Uygulama için kullanacağınız MySQL hesabının bu veritabanında tablo oluşturma ve veri okuma/yazma yetkisi olmalıdır.

```sql
CREATE DATABASE IF NOT EXISTS `mobile-programming` CHARACTER SET utf8mb4;
```

### 2. API'yi başlatın

[Veritabanı ayarları](backend/src/main/resources/application.properties) varsayılan olarak `localhost:3306` adresini kullanır. Projenin kök dizininden başlayın. İlk satırlardaki sorulara MySQL hesabınızın bilgilerini girin.

```bash
cd backend
printf 'MySQL kullanıcı adı: '
read -r SPRING_DATASOURCE_USERNAME
printf 'MySQL parolası: '
read -rs SPRING_DATASOURCE_PASSWORD
printf '\n'
export SPRING_DATASOURCE_USERNAME SPRING_DATASOURCE_PASSWORD
./gradlew bootRun --args='--spring.jpa.hibernate.ddl-auto=update'
```

Projede `ddl-auto=none` olduğu için boş bir veritabanında tablolar otomatik oluşmaz. İlk çalıştırmada yukarıdaki `update` seçeneği eksik tabloları oluşturur. Sonraki çalıştırmalarda bağlantı bilgileri tanımlıyken `./gradlew bootRun` yeterlidir.

**Yönetim paneli (isteğe bağlı)** — Yerel test hesabınızı oluşturduktan sonra profilde görünen kullanıcı ID’sini `ADMIN_USER_ID` ortam değişkenine atayıp API’yi yeniden başlatın. Yeniden giriş yaptığınızda panel açılır. Değişken tanımlı değilse tüm hesaplar ana sayfaya yönlendirilir. Bu ayar yalnızca ekran seçimini belirler.

### 3. Örnek bir sefer ekleyin

API çalışırken ikinci bir terminal açın. Aşağıdaki komut bugüne ait bir İstanbul → Ankara seferi ekler. Her çalıştırma yeni bir kayıt oluşturur.

```bash
today=$(date +%Y-%m-%d)
curl -fsS http://localhost:8080/api/bus/add \
  -H 'Content-Type: application/json' \
  --data-binary @- <<JSON
{
  "departure_city": "İstanbul",
  "arrival_city": "Ankara",
  "company_name": "Örnek Turizm",
  "capacity": 45,
  "price": 650,
  "trip_duration": "7 sa 30 dk",
  "seat_type": "2+1",
  "company_logo_url": "",
  "date": "$today",
  "departure_time": "09:00",
  "arrival_time": "16:30"
}
JSON
```

Aynı terminalde arama isteğini çalıştırın. Dönen JSON listesinde **Örnek Turizm** seferini görmelisiniz.

```bash
curl -fsSG http://localhost:8080/api/bus/search \
  --data-urlencode 'from=İstanbul' \
  --data-urlencode 'to=Ankara' \
  --data-urlencode "date=$today"
```

### 4. Android uygulamasını çalıştırın

1. Android Studio'da [android](android/) klasörünü açın ve Gradle eşitlemesini tamamlayın.
2. Android 10 (API 29) veya üzeri bir emülatörde `app` modülünü çalıştırın. API aynı bilgisayarda açık kalmalıdır.
3. Bir test hesabı oluşturup giriş yapın. **Otobüs Bileti** sekmesinde İstanbul → Ankara güzergâhını ve bugünün tarihini seçip **Otobüs Bileti Bul** düğmesine dokunun.
4. Örnek seferi açıp boş bir koltuk seçin. Rezervasyonu **Profil → Seyahatlerim** altında kontrol edin.

Emülatör, bilgisayardaki API'ye `http://10.0.2.2:8080/` üzerinden bağlanır. Fiziksel cihazda denemek için aynı yerel ağdaki bilgisayarın IP adresini hem [RetrofitInstance.kt](android/app/src/main/java/com/example/mobileprogrammingproject/api/RetrofitInstance.kt) hem de [network_security_config.xml](android/app/src/main/res/xml/network_security_config.xml) içinde güncelleyin.

## REST API

Arama istekleri `from`, `to` ve `date` sorgu parametrelerini alır. Tarih biçimi `YYYY-MM-DD` şeklindedir. Hesap işlemleri için `POST /api/auth/signup` ve `POST /api/auth/login` kullanılır.

| İşlem | Otobüs | Uçak |
| --- | --- | --- |
| Sefer ara | `GET /api/bus/search` | `GET /api/flights/search` |
| Koltuk ayırt | `POST /api/reservations/reserve` | `POST /api/flight-reservations/reserve` |
| Rezervasyonları listele | `GET /api/reservations/user/{userId}` | `GET /api/flight-reservations/user/{userId}` |
| Rezervasyonu iptal et | `DELETE /api/reservations/cancel/{reservationId}` | `DELETE /api/flight-reservations/{id}` |

## Geliştirme

Android ve API bağımsız Gradle projeleridir. Aşağıdaki komutları depo kökünden çalıştırın.

```bash
(cd android && ./gradlew assembleDebug)
(cd backend && ./gradlew compileJava)
```

Yerel belgeleri `local-only/` altında saklayın. Yeni bir klonda, dosya adlarını ve metinlerdeki uzun sayı dizilerini commit öncesi kontrol etmek için `git config --local core.hooksPath .githooks` komutunu bir kez çalıştırın.

## Güvenlik

> [!WARNING]
> Bu sürümü yalnızca yerel test verileriyle kullanın. API, kullanıcı parolalarını düz metin olarak saklıyor ve yönetim işlemlerinde sunucu tarafında yetki kontrolü yapmıyor. Android uygulaması API'ye HTTP üzerinden bağlanıyor.

Veritabanı bağlantısı için ortam değişkenlerini kullanın. Parolaları ve kişisel verileri kaynak dosyalara eklemeyin.

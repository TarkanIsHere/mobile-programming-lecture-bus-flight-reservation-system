package com.example.mobileprogrammingproject.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun InfoScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 80.dp)    ) {



        Spacer(modifier = Modifier.height(20.dp))

        InfoCard(
            title = "🚌 Otobüs Yolculukları",
            content = """
Türkiye'de şehirler arası ulaşımın en yaygın yolu otobüstür.

• Seferler genellikle 2+1 veya 2+2 koltuk düzenindedir
• Koltuk seçimi yolcuya aittir
• Aynı koltuğa iki bilet satılamaz
• Firmalar mola ve ikram hizmeti sunar
• Kimlik ibrazı zorunludur
• Çoğu otobüste USB ve Wi-Fi bulunur
            """.trimIndent()
        )

        Spacer(modifier = Modifier.height(12.dp))

        InfoCard(
            title = "✈️ Uçak Yolculukları",
            content = """
Türkiye içi uçuşlar hızlı ve güvenlidir.

• T.C. kimlik kartı ile uçuş yapılabilir
• Koltuk düzeni genellikle 3+3 şeklindedir
• Online check-in büyük kolaylık sağlar
• El bagajı ve kayıtlı bagaj kuralları firmaya göre değişir
• Güvenlik kontrolleri zorunludur
            """.trimIndent()
        )

        Spacer(modifier = Modifier.height(12.dp))

        InfoCard(
            title = "🎟️ Bilet ve Rezervasyon",
            content = """
Bilet alırken dikkat edilmesi gerekenler:

• Tarih ve saat bilgileri mutlaka kontrol edilmelidir
• Aynı kullanıcı birden fazla bilet alabilir
• Koltuk seçimi rezervasyon sırasında yapılır
• Dijital biletler geçerlidir
• Bilet bilgileri profil ekranında görüntülenebilir
            """.trimIndent()
        )

        Spacer(modifier = Modifier.height(12.dp))

        InfoCard(
            title = "🔁 İptal ve Değişiklik",
            content = """
İptal ve değişiklik koşulları firmaya göre değişir.

• Bazı biletler iade edilemez
• Sefer saatine yaklaştıkça kesinti artabilir
• İptal edilen biletlerin iadesi bankaya göre değişir
• Değişikliklerde ek ücret alınabilir
            """.trimIndent()
        )

        Spacer(modifier = Modifier.height(12.dp))

        InfoCard(
            title = "🧳 Bagaj Kuralları",
            content = """
Bagaj kuralları yolculuk türüne göre değişir.

• Otobüslerde genellikle 1–2 valiz ücretsizdir
• Uçaklarda el bagajı sınırlıdır
• Fazla bagaj ek ücrete tabidir
• Kesici ve yanıcı maddeler yasaktır
            """.trimIndent()
        )

        Spacer(modifier = Modifier.height(12.dp))

        InfoCard(
            title = "⚠️ Yoğunluk ve Öneriler",
            content = """
Yolculuk öncesi dikkat edilmesi gerekenler:

• Resmi tatillerde seferler hızla dolabilir
• Bayram dönemlerinde erken bilet alınması önerilir
• Terminale ve havalimanına erken gidilmelidir
• Koltuk ve bilet bilgileri kontrol edilmelidir
            """.trimIndent()
        )

        Spacer(modifier = Modifier.height(12.dp))

        InfoCard(
            title = "ℹ️ Genel Bilgiler",
            content = """
• Yolculuk sırasında emniyet kemeri takılmalıdır
• Kurallara uymayan yolcular yolculuktan men edilebilir
• Bilet bilgileri paylaşılmamalıdır
• Sorular için firma müşteri hizmetleriyle iletişime geçilebilir
            """.trimIndent()
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}


@Composable
fun InfoCard(
    title: String,
    content: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(16.dp)
    ) {

        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = content,
            fontSize = 13.sp,
            lineHeight = 20.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.75f),
            fontWeight = FontWeight.Normal
        )
    }
}

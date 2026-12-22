package com.example.mobileprogrammingproject.screens

import android.annotation.SuppressLint
import android.content.res.Configuration
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AirplanemodeActive
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.mobileprogrammingproject.models.LoginUIState
import com.example.mobileprogrammingproject.models.LoginViewModel
import com.example.mobileprogrammingproject.navigator.AppNavGraph
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.mobileprogrammingproject.ui.theme.CheaperTransportTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        enableEdgeToEdge()
        setContent {
            CheaperTransportTheme {
                /*
                val navController = rememberNavController()
                AppNavGraph(navController)
                */
                AppScaffold()
            }

        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun AppScaffold() {

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val context = LocalContext.current

    // Login ekranında geri tuşu uygulamayı kapat
    if (currentRoute == "login") {
        BackHandler {
            (context as? MainActivity)?.finish()
        }
    }

    Scaffold(
        containerColor = Color.Transparent,

        //  PADDING TAMAMEN KAPALI
        contentWindowInsets = WindowInsets(0),

        bottomBar = {
            if (currentRoute !in listOf("login", "signup", "addBus", "addFlight")) {
                AppleStyleBottomBar(navController)
            }
        }
    ) {

        AppNavGraph(navController)
    }
}
@Composable
fun LoginScreen(
    onLoginClick: (String, String) -> Unit,
    onSignUpClick: () -> Unit
) {
    val context = LocalContext.current

    // Geri tuşuna basıldığında uygulamayı kapat
    BackHandler {
        (context as? MainActivity)?.finish()
    }

    var username by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var passwordVisible by rememberSaveable { mutableStateOf(false) }

    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    val screenHeight = configuration.screenHeightDp.dp

    val primaryGradient = Brush.horizontalGradient(
        listOf(
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.primary.copy(alpha = 0.85f)
        )
    )

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .then(
                    if (isLandscape) {
                        Modifier.verticalScroll(rememberScrollState())
                    } else {
                        Modifier
                    }
                )
                .padding(WindowInsets.systemBars.asPaddingValues())
                .padding(horizontal = 24.dp)
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = screenHeight),
                contentAlignment = Alignment.Center
            ) {

                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                    // APP NAME
                    GradientText(
                        text = "CheaperTransport",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        gradient = primaryGradient
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Otobüs & Uçak Bilet Rezervasyonu",
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    TransportSlidingAnimation()

                    Spacer(modifier = Modifier.height(32.dp))

                    // LOGIN CARD
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        elevation = CardDefaults.cardElevation(0.dp)
                    ) {
                        Column(modifier = Modifier.padding(24.dp)) {

                            InputField(
                                value = username,
                                onValueChange = { username = it },
                                placeholder = "Username",
                                leadingIcon = Icons.Default.Person
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            InputField(
                                value = password,
                                onValueChange = { password = it },
                                placeholder = "••••••••",
                                leadingIcon = Icons.Default.Lock,
                                trailingIcon = Icons.Default.Visibility,
                                isPassword = true,
                                passwordVisible = passwordVisible,
                                onTogglePassword = {
                                    passwordVisible = !passwordVisible
                                }
                            )

                            Spacer(modifier = Modifier.height(24.dp))

                            // LOGIN BUTTON
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(54.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(primaryGradient)
                                    .clickable {
                                        onLoginClick(username, password)
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = "Giriş Yap",
                                        color = MaterialTheme.colorScheme.onPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Icon(
                                        imageVector = Icons.Default.ArrowForward,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onPrimary
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(horizontalArrangement = Arrangement.Center) {
                        Text(
                            text = "Hesabın yok mu?",
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Kayıt Ol",
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.clickable { onSignUpClick() }
                        )
                    }
                }
            }
        }
    }
}









@Composable
fun InputField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    leadingIcon: ImageVector,
    trailingIcon: ImageVector? = null,
    isPassword: Boolean = false,
    passwordVisible: Boolean = false,
    onTogglePassword: (() -> Unit)? = null
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {

            Icon(
                imageVector = leadingIcon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
            )

            Spacer(modifier = Modifier.width(12.dp))

            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                visualTransformation =
                    if (isPassword && !passwordVisible)
                        PasswordVisualTransformation()
                    else
                        VisualTransformation.None,
                modifier = Modifier.weight(1f),
                textStyle = MaterialTheme.typography.bodyMedium.copy(
                    color = MaterialTheme.colorScheme.onBackground
                ),
                decorationBox = { inner ->
                    if (value.isEmpty()) {
                        Text(
                            text = placeholder,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
                        )
                    }
                    inner()
                }
            )

            if (trailingIcon != null && onTogglePassword != null) {
                Icon(
                    imageVector = trailingIcon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f),
                    modifier = Modifier.clickable { onTogglePassword() }
                )
            }
        }
    }
}

@Composable
fun TransportSlidingAnimation() {
    var isPlane by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(2000)
            isPlane = !isPlane
        }
    }

    val iconGradient = Brush.horizontalGradient(
        listOf(
            MaterialTheme.colorScheme.onBackground,
            MaterialTheme.colorScheme.primary
        )
    )

    AnimatedContent(
        targetState = isPlane,
        transitionSpec = {
            slideInHorizontally { it } + fadeIn() togetherWith
                    slideOutHorizontally { -it } + fadeOut()
        },
        label = "Slide"
    ) { showPlane ->

        GradientIcon(
            imageVector = if (showPlane)
                Icons.Default.AirplanemodeActive
            else
                Icons.Default.DirectionsBus,
            modifier = Modifier.size(120.dp),
            gradient = iconGradient
        )
    }
}



// Login durumuna göre yönlendirme yapan yer. Login başarılıysa home kısmına yönlendirilir.
@Composable
fun LoginRoute(
    navController: NavController,
    viewModel: LoginViewModel = viewModel()
) {
    val state = viewModel.loginState
    val context = LocalContext.current

    LoginScreen(
        onLoginClick = viewModel::login,
        onSignUpClick = { navController.navigate("signup") }
    )

    when (state) {

        is LoginUIState.Success -> {
            LaunchedEffect(state) {
                navController.navigate(if (state.admin) "admin" else "home") {
                    popUpTo("login") { inclusive = true }
                }
            }
        }

        LoginUIState.Error -> {
            Toast.makeText(context, "Invalid credentials", Toast.LENGTH_SHORT).show()
        }

        else -> {}
    }
}



@Composable
fun GradientIcon(
    imageVector: ImageVector,
    modifier: Modifier = Modifier,
    gradient: Brush
) {
    Box(
        modifier = modifier
            .graphicsLayer(compositingStrategy = CompositingStrategy.Offscreen) // ÖNEMLİ!!!
            .drawWithCache {
                onDrawWithContent {
                    drawContent() // ikonun kendisi
                    drawRect(gradient, blendMode = BlendMode.SrcIn) // gradient’i mask olarak uygula
                }
            }
    ) {
        Icon(
            imageVector = imageVector,
            contentDescription = null,
            tint = Color.White,   // Gradient mask için beyaz şart!
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
fun GradientText(
    text: String,
    style: androidx.compose.ui.text.TextStyle,
    gradient: Brush,
    modifier: Modifier = Modifier
) {
    Text(
        text = text,
        style = style,
        modifier = modifier
            .graphicsLayer(compositingStrategy = CompositingStrategy.Offscreen)
            .drawWithCache {
                onDrawWithContent {
                    drawContent() // normal text çizimi
                    drawRect(
                        brush = gradient,
                        blendMode = BlendMode.SrcIn // gradienti yazıya uygula
                    )
                }
            }
    )
}

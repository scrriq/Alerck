package com.example.impromission.account

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.impromission.account.db.UserEntity
import com.example.impromission.ui.theme.AppTheme
import com.example.impromission.ui.theme.ImproGradient
import kotlinx.coroutines.launch

class MainPageAccount : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                AppTheme {
                    AccountNavigationHost()
                }
            }
        }
    }
}

@Composable
fun AccountNavigationHost() {
    val context = LocalContext.current
    val repo = remember { AuthRepository(context.applicationContext) }
    val scope = rememberCoroutineScope()
    val navController = rememberNavController()

    var currentUser by remember { mutableStateOf(repo.currentUser()) }
    var error by remember { mutableStateOf<String?>(null) }
    var loading by remember { mutableStateOf(false) }
    val startDestination = remember {
        if (repo.currentUser() != null) "profile" else "signIn"
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // Экран авторизации
        composable("signIn") {
            SignInScreen(
                error = error,
                loading = loading,
                onSignIn = { login, password ->
                    scope.launch {
                        loading = true
                        error = null
                        val result = repo.signIn(login, password)
                        loading = false
                        when (result) {
                            is AuthResult.Success -> {
                                currentUser = result.user
                                navController.navigate("profile") {
                                    popUpTo("signIn") { inclusive = true }
                                }
                            }
                            is AuthResult.Error -> error = result.message
                        }
                    }
                },
                onSignUpClick = {
                    error = null
                    navController.navigate("signUp")
                }
            )
        }

        // Экран регистрации
        composable("signUp") {
            SignUpScreen(
                error = error,
                loading = loading,
                onSignUp = { login, email, password ->
                    scope.launch {
                        loading = true
                        error = null
                        val result = repo.signUp(login, email, password)
                        loading = false
                        when (result) {
                            is AuthResult.Success -> {
                                currentUser = result.user
                                navController.navigate("profile") {
                                    popUpTo("signIn") { inclusive = true }
                                }
                            }
                            is AuthResult.Error -> error = result.message
                        }
                    }
                },
                onSignInClick = {
                    error = null
                    navController.navigate("signIn") {
                        popUpTo("signIn") { inclusive = true }
                    }
                }
            )
        }

        // Экран профиля (после авторизации)
        composable("profile") {
            ProfileScreen(
                user = currentUser,
                onLogout = {
                    repo.logout()
                    currentUser = null
                    error = null
                    navController.navigate("signIn") {
                        popUpTo("profile") { inclusive = true }
                    }
                }
            )
        }
    }
}

@Composable
fun ProfileScreen(user: UserEntity?, onLogout: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.Transparent,
        contentColor = MaterialTheme.colorScheme.onBackground
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(ImproGradient)
                .padding(32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Профиль",
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(12.dp))
            Box(
                modifier = Modifier
                    .width(44.dp)
                    .height(3.dp)
                    .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(2.dp))
            )
            Spacer(modifier = Modifier.height(24.dp))
            if (user != null) {
                Text(
                    text = user.login,
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.headlineSmall,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = user.email,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(24.dp))
            }
            Button(
                onClick = onLogout,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("Выйти")
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ProfileScreenFilledPreview() {
    AppTheme {
        ProfileScreen(
            user = UserEntity(
                id = 1,
                login = "user",
                email = "user@example.com",
                passwordHash = "",
                salt = ""
            ),
            onLogout = {}
        )
    }
}

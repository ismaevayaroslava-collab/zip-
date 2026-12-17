
package com.example.smartboxstorage

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.smartboxstorage.data.*
import com.example.smartboxstorage.navigation.Routes
import com.example.smartboxstorage.screens.ApiTestScreen
import com.example.smartboxstorage.screens.booking.BookingScreen
import com.example.smartboxstorage.screens.boxes.BoxDetailScreen
import com.example.smartboxstorage.screens.boxes.BoxesListScreen
import com.example.smartboxstorage.screens.control.BoxControlScreen
import com.example.smartboxstorage.screens.home.HomeScreen
import com.example.smartboxstorage.screens.login.LoginScreen
import com.example.smartboxstorage.screens.login.RegistrationScreen
import com.example.smartboxstorage.screens.notifications.NotificationsScreen
import com.example.smartboxstorage.screens.profile.ProfileScreen
import com.example.smartboxstorage.ui.theme.SmartBoxStorageTheme
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SmartBoxStorageTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val scope = rememberCoroutineScope()

                    var currentClientId by remember {
                        mutableStateOf<Int?>(null)
                    }

                    var isLoading by remember {
                        mutableStateOf(false)
                    }

                    var errorMessage by remember {
                        mutableStateOf<String?>(null)
                    }

                    NavHost(
                        navController = navController,
                        startDestination = Routes.LOGIN
                    ) {

                        // ВХОД

                        composable(Routes.LOGIN) {

                            LoginScreen(
                                isLoading = isLoading,
                                errorMessage = errorMessage,

                                onLoginClick = { email, password ->

                                    scope.launch {
                                        isLoading = true
                                        errorMessage = null

                                        try {
                                            val client =
                                                RetrofitClient.apiService.loginClient(
                                                    LoginRequest(
                                                        email = email.trim(),
                                                        password = password
                                                    )
                                                )

                                            if (client.clientId != null) {
                                                currentClientId = client.clientId

                                                navController.navigate(
                                                    Routes.HOME
                                                ) {
                                                    popUpTo(Routes.LOGIN) {
                                                        inclusive = true
                                                    }
                                                    launchSingleTop = true
                                                }
                                            } else {
                                                errorMessage =
                                                    "Не удалось выполнить вход."
                                            }

                                        } catch (e: HttpException) {
                                            errorMessage = when (e.code()) {
                                                401 ->
                                                    "Неверный email или пароль."

                                                400 ->
                                                    "Проверьте введённые данные."

                                                else ->
                                                    "Ошибка сервера."
                                            }
                                        } catch (e: IOException) {
                                            errorMessage =
                                                "Нет соединения с сервером."
                                        } catch (e: Exception) {
                                            errorMessage =
                                                "Произошла ошибка при входе."
                                        } finally {
                                            isLoading = false
                                        }
                                    }
                                },

                                onRegisterClick = {
                                    errorMessage = null
                                    navController.navigate(Routes.REGISTER)
                                }
                            )
                        }

                        // РЕГИСТРАЦИЯ

                        composable(Routes.REGISTER) {

                            RegistrationScreen(
                                isLoading = isLoading,
                                errorMessage = errorMessage,

                                onLoginClick = {
                                    errorMessage = null
                                    navController.popBackStack()
                                },

                                onRegisterClick = {
                                        fullName,
                                        phone,
                                        email,
                                        address,
                                        passportData,
                                        password ->

                                    scope.launch {
                                        isLoading = true
                                        errorMessage = null

                                        try {
                                            val client =
                                                RetrofitClient.apiService.registerClient(
                                                    RegisterRequest(
                                                        fullName = fullName,
                                                        phone = phone,
                                                        email = email,
                                                        address = address.ifBlank {
                                                            null
                                                        },
                                                        passportData = passportData,
                                                        password = password
                                                    )
                                                )

                                            if (client.clientId != null) {
                                                currentClientId = client.clientId

                                                navController.navigate(
                                                    Routes.HOME
                                                ) {
                                                    popUpTo(0) {
                                                        inclusive = true
                                                    }
                                                    launchSingleTop = true
                                                }
                                            } else {
                                                errorMessage =
                                                    "Регистрация не завершена."
                                            }

                                        } catch (e: HttpException) {
                                            errorMessage = when (e.code()) {
                                                400 ->
                                                    "Email или телефон уже используются либо данные некорректны."

                                                else ->
                                                    "Ошибка сервера при регистрации."
                                            }
                                        } catch (e: IOException) {
                                            errorMessage =
                                                "Не удалось подключиться к серверу."
                                        } catch (e: Exception) {
                                            errorMessage =
                                                "Ошибка регистрации. Попробуйте ещё раз."
                                        } finally {
                                            isLoading = false
                                        }
                                    }
                                }
                            )
                        }

                        // ГЛАВНЫЙ ЭКРАН

                        composable(Routes.HOME) {
                            HomeScreen(
                                onNavigateToBoxes = {
                                    navController.navigate(
                                        Routes.BOXES_LIST
                                    )
                                },
                                onNavigateToProfile = {
                                    navController.navigate(
                                        Routes.PROFILE
                                    )
                                },
                                onNavigateToNotifications = {
                                    navController.navigate(
                                        Routes.NOTIFICATIONS
                                    )
                                }
                            )
                        }

                        // СПИСОК БОКСОВ

                        composable(Routes.BOXES_LIST) {
                            BoxesListScreen(
                                onBackClick = {
                                    navController.popBackStack()
                                },
                                onBoxClick = { boxId ->
                                    navController.navigate(
                                        Routes.boxDetail(boxId)
                                    )
                                }
                            )
                        }

                        // ДЕТАЛИ БОКСА

                        composable(Routes.BOX_DETAIL) { entry ->
                            val boxId = entry.arguments
                                ?.getString("boxId")
                                ?.toIntOrNull() ?: 1

                            BoxDetailScreen(
                                boxId = boxId,
                                onBackClick = {
                                    navController.popBackStack()
                                },
                                onBookingClick = {
                                    navController.navigate(
                                        Routes.booking(boxId)
                                    )
                                },
                                onControlClick = {
                                    navController.navigate(
                                        Routes.boxControl(boxId)
                                    )
                                }
                            )
                        }

                        // БРОНИРОВАНИЕ

                        composable(Routes.BOOKING) { entry ->
                            val boxId = entry.arguments
                                ?.getString("boxId")
                                ?.toIntOrNull() ?: 1

                            BookingScreen(
                                boxId = boxId,
                                onBackClick = {
                                    navController.popBackStack()
                                }
                            )
                        }

                        // УПРАВЛЕНИЕ БОКСОМ

                        composable(Routes.BOX_CONTROL) { entry ->
                            val boxId = entry.arguments
                                ?.getString("boxId")
                                ?.toIntOrNull() ?: 1

                            BoxControlScreen(
                                boxId = boxId,
                                onBackClick = {
                                    navController.popBackStack()
                                }
                            )
                        }

                        // ПРОФИЛЬ

                        composable(Routes.PROFILE) {
                            val clientId = currentClientId

                            if (clientId != null) {
                                ProfileScreen(
                                    clientId = clientId,
                                    onBackClick = {
                                        navController.popBackStack()
                                    },
                                    onLogoutClick = {
                                        currentClientId = null

                                        navController.navigate(
                                            Routes.LOGIN
                                        ) {
                                            popUpTo(0) {
                                                inclusive = true
                                            }
                                        }
                                    }
                                )
                            } else {
                                Text("Необходимо авторизоваться")
                            }
                        }

                        // УВЕДОМЛЕНИЯ

                        composable(Routes.NOTIFICATIONS) {
                            NotificationsScreen(
                                onBackClick = {
                                    navController.popBackStack()
                                }
                            )
                        }

                        // ТЕСТ API

                        composable(Routes.API_TEST) {
                            ApiTestScreen(
                                onBackClick = {
                                    navController.popBackStack()
                                }
                            )
                        }
                    }

                    // ВРЕМЕННАЯ КНОПКА API

                    Box(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        FloatingActionButton(
                            onClick = {
                                navController.navigate(Routes.API_TEST)
                            },
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .padding(16.dp)
                        ) {
                            Text("API")
                        }
                    }
                }
            }
        }
    }
}

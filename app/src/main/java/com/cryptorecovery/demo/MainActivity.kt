package com.cryptorecovery.demo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.HeadsetMic
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.cryptorecovery.demo.ui.CryptoRecoveryViewModel
import com.cryptorecovery.demo.ui.components.PrimaryNeonButton
import com.cryptorecovery.demo.ui.screens.HistoryScreen
import com.cryptorecovery.demo.ui.screens.HomeScreen
import com.cryptorecovery.demo.ui.screens.ProfileScreen
import com.cryptorecovery.demo.ui.screens.SupportScreen
import com.cryptorecovery.demo.ui.theme.CaptionLavender
import com.cryptorecovery.demo.ui.theme.CryptoRecoveryTheme
import com.cryptorecovery.demo.ui.theme.NavBg
import com.cryptorecovery.demo.ui.theme.NeonViolet
import com.cryptorecovery.demo.ui.theme.NeonVioletSoft
import com.cryptorecovery.demo.ui.theme.ObsidianBg

private data class NavDestination(val route: String, val label: String, val icon: ImageVector)

private val destinations = listOf(
    NavDestination("home", "Головна", Icons.Default.Home),
    NavDestination("history", "Історія", Icons.Default.History),
    NavDestination("support", "Підтримка", Icons.Default.HeadsetMic),
    NavDestination("profile", "Профіль", Icons.Default.Person)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CryptoRecoveryTheme {
                CryptoRecoveryApp()
            }
        }
    }
}

@Composable
fun CryptoRecoveryApp(vm: CryptoRecoveryViewModel = viewModel()) {
    val state by vm.state.collectAsState()
    val navController = rememberNavController()
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route ?: "home"

    if (state.signedOut) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(ObsidianBg)
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("Crypto Recovery", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                Text("Демонстраційний режим. Без паролів і ключів.", color = CaptionLavender, fontSize = 14.sp)
                PrimaryNeonButton(text = "Увійти в DEMO-профіль") {
                    vm.setSignedOut(false)
                }
            }
        }
        return
    }

    Scaffold(
        containerColor = ObsidianBg,
        bottomBar = {
            NavigationBar(containerColor = NavBg, tonalElevation = 0.dp) {
                destinations.forEach { dest ->
                    val selected = currentRoute == dest.route
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            if (currentRoute != dest.route) {
                                navController.navigate(dest.route) {
                                    popUpTo("home") { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        icon = { Icon(dest.icon, contentDescription = dest.label) },
                        label = { Text(dest.label, fontSize = 11.sp, maxLines = 1) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = NeonVioletSoft,
                            selectedTextColor = NeonVioletSoft,
                            indicatorColor = NeonViolet.copy(alpha = 0.25f),
                            unselectedIconColor = CaptionLavender,
                            unselectedTextColor = CaptionLavender
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") {
                HomeScreen(
                    state = state,
                    onWithdraw = vm::submitDemoWithdraw,
                    onAdvanceTask = vm::advanceCurrentTask,
                    onOpenHistory = { navController.navigate("history") },
                    onOpenProfile = { navController.navigate("profile") }
                )
            }
            composable("history") { HistoryScreen(state = state) }
            composable("support") {
                SupportScreen(state = state, onCreateTicket = vm::createSupportTicket)
            }
            composable("profile") {
                ProfileScreen(
                    state = state,
                    onRedeemPromo = vm::redeemPromo,
                    onUpdateSettings = vm::updateSettings,
                    onSignOut = { vm.setSignedOut(true) },
                    onResetDemo = vm::resetDemo
                )
            }
        }
    }
}

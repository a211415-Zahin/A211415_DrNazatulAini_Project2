package com.example.a211415_drnazatulaini_project2

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.a211415_drnazatulaini_project2.ui.theme.A211415_DrNazatulAini_Project2Theme

class MainActivity : ComponentActivity() {
    private val viewModel: AppViewModel by viewModels()
    private lateinit var nav: NavController

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            nav.navigate("scanner_screen")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            A211415_DrNazatulAini_Project2Theme {
                val navController = rememberNavController()
                nav = navController

                NavHost(navController = navController, startDestination = "home_screen") {
                    composable("home_screen") {
                        MainScreen(navController, viewModel, onScanClick = {
                            checkCameraPermission()
                        })
                    }
                    composable("scanner_screen") {
                        ScannerScreen(navController, viewModel)
                    }
                    composable("scan_result_screen") {
                        ScanResultScreen(navController, viewModel)
                    }
                    composable(
                        route = "subcategory_screen/{categoryName}",
                        arguments = listOf(navArgument("categoryName") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val categoryName = backStackEntry.arguments?.getString("categoryName") ?: ""
                        SubcategoryScreen(navController, categoryName)
                    }
                    composable(
                        route = "product_screen/{itemName}",
                        arguments = listOf(navArgument("itemName") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val itemName = backStackEntry.arguments?.getString("itemName") ?: ""
                        ProductScreen(navController, itemName, viewModel)
                    }
                    composable("cart_screen") {
                        CartScreen(navController, viewModel)
                    }
                    composable("profile_screen") {
                        ProfileScreen(navController)
                    }
                }
            }
        }
    }

    private fun checkCameraPermission() {
        when {
            ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED -> {
                nav.navigate("scanner_screen")
            }
            else -> {
                requestPermissionLauncher.launch(Manifest.permission.CAMERA)
            }
        }
    }
}

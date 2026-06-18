package com.example.a211415_drnazatulaini_project2

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavController, viewModel: AppViewModel, onScanClick: () -> Unit) {
    var searchQuery by remember { mutableStateOf("") }
    var submittedQuery by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.primary).statusBarsPadding().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("PriceSpy", color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Icon(
                painter = painterResource(id = android.R.drawable.ic_menu_search), contentDescription = "Search", tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.clickable { submittedQuery = searchQuery }
            )
        }

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
            placeholder = { Text("Search products...", fontSize = 14.sp) },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary, unfocusedBorderColor = MaterialTheme.colorScheme.outline
            )
        )

        Column(modifier = Modifier.fillMaxWidth().weight(1f).padding(horizontal = 16.dp).verticalScroll(rememberScrollState())) {
            val query = submittedQuery.lowercase()

            if (query.isEmpty() || "fresh food".contains(query) || "chicken,fish,meat".contains(query)) {
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp).clickable { navController.navigate("subcategory_screen/Fresh Food") },
                    colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.primaryContainer), elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
                ) { CategoryContent(R.drawable.ic_fresh, "Fresh Food", "Chicken,Fish,Meat") }
            }

            if (query.isEmpty() || "dry food".contains(query) || "onion,potatoes,peanut".contains(query)) {
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp).clickable { navController.navigate("subcategory_screen/Dry Food") },
                    colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer), elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
                ) { CategoryContent(R.drawable.ic_dry, "Dry Food", "Onion,Potatoes,Peanut") }
            }

            if (query.isEmpty() || "package food".contains(query) || "sugar,oil,flour".contains(query)) {
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp).clickable { navController.navigate("subcategory_screen/Package Food") },
                    colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer), elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
                ) { CategoryContent(R.drawable.ic_packaging, "Package Food", "Sugar,Oil,Flour") }
            }

            if (query.isEmpty() || "baby product".contains(query) || "pampers,baby milk,baby food".contains(query)) {
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp).clickable { navController.navigate("subcategory_screen/Baby Product") },
                    colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.errorContainer), elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
                ) { CategoryContent(R.drawable.ic_baby, "Baby Product", "Pampers,Baby Milk,Baby Food") }
            }

            if (query.isEmpty() || "cleanliness".contains(query) || "self care,home care".contains(query)) {
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp).clickable { navController.navigate("subcategory_screen/Cleanliness") },
                    colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant), elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
                ) { CategoryContent(R.drawable.ic_clean, "Cleanliness", "Self Care,Home Care") }
            }

            if (query.isEmpty() || "drink".contains(query) || "beverage ingredient,available drink".contains(query)) {
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp).clickable { navController.navigate("subcategory_screen/Drink") },
                    colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh), elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
                ) { CategoryContent(R.drawable.ic_drink, "Drink", "Beverage Ingredient,Available Drink") }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surface).padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            NavBarItem("Home", android.R.drawable.ic_menu_view, MaterialTheme.colorScheme.primary, onClick = { navController.navigate("home_screen") })
            NavBarItem("Cart", Icons.Default.ShoppingCart, MaterialTheme.colorScheme.outline, onClick = { navController.navigate("cart_screen") })
            NavBarItem("Scan", android.R.drawable.ic_menu_camera, MaterialTheme.colorScheme.outline, onClick = { onScanClick() })
            NavBarItem(
                label = "Profile",
                icon = android.R.drawable.ic_menu_info_details,
                tintColor = MaterialTheme.colorScheme.outline,
                onClick = { navController.navigate("profile_screen") }
            )
        }
    }
}

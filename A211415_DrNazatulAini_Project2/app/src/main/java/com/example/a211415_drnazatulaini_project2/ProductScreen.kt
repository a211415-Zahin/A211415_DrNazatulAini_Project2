package com.example.a211415_drnazatulaini_project2

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductScreen(navController: NavController, itemName: String, viewModel: AppViewModel) {


    val productList = when (itemName) {
        "CHICKEN" -> listOf(
            ProductData(name = "CLEAN CHICKEN", minPrice = 7.79, maxPrice = 11.30),
            ProductData(name = "CHICKEN DRUM STICK", minPrice = 8.50, maxPrice = 12.50)
        )
        "FISH" -> listOf(
            ProductData(name = "IKAN KELI", minPrice = 5.00, maxPrice = 8.00),
            ProductData(name = "IKAN TALAPIA", minPrice = 10.00, maxPrice = 15.00)
        )
        "MEAT" -> listOf(
            ProductData(name = "DAGING KAMBING", minPrice = 35.00, maxPrice = 45.00),
            ProductData(name = "DAGING KERBAU", minPrice = 20.00, maxPrice = 28.00)
        )
        "ONION" -> listOf(
            ProductData(name = "BAWANG PUTIH", minPrice = 2.50, maxPrice = 4.00),
            ProductData(name = "BAWANG MERAH", minPrice = 3.00, maxPrice = 5.50)
        )
        "POTATOES" -> listOf(
            ProductData(name = "UBI KENTANG HOLLAND", minPrice = 4.00, maxPrice = 6.50),
            ProductData(name = "UBI KENTANG IMPORT", minPrice = 3.50, maxPrice = 5.00)
        )
        "PEANUT" -> listOf(
            ProductData(name = "KACANG TANAH", minPrice = 3.00, maxPrice = 5.00),
            ProductData(name = "KACANG DAL", minPrice = 4.50, maxPrice = 7.00)
        )
        "SUGAR" -> listOf(
            ProductData(name = "GULA MERAH", minPrice = 3.50, maxPrice = 4.50),
            ProductData(name = "GULA PUTIH", minPrice = 2.80, maxPrice = 3.20)
        )
        "OIL" -> listOf(
            ProductData(name = "MINYAK JAGUNG", minPrice = 12.00, maxPrice = 18.00),
            ProductData(name = "MINYAK MASAK", minPrice = 2.50, maxPrice = 4.00)
        )
        "FLOUR" -> listOf(
            ProductData(name = "TEPUNG GANDUM", minPrice = 2.50, maxPrice = 3.50),
            ProductData(name = "TEPUNG JAGUNG", minPrice = 3.00, maxPrice = 4.50)
        )
        "PAMPERS" -> listOf(
            ProductData(name = "DRYPERS", minPrice = 28.00, maxPrice = 35.00),
            ProductData(name = "DRYTAPE", minPrice = 25.00, maxPrice = 32.00)
        )
        "BABY MILK" -> listOf(
            ProductData(name = "LACTOGEN", minPrice = 22.00, maxPrice = 28.00),
            ProductData(name = "DUMEX", minPrice = 20.00, maxPrice = 26.00)
        )
        "BABY FOOD" -> listOf(
            ProductData(name = "BISKUT", minPrice = 5.00, maxPrice = 8.00),
            ProductData(name = "GANDUM MADU", minPrice = 6.00, maxPrice = 9.00)
        )
        "SELF CARE" -> listOf(
            ProductData(name = "UBAT GIGI", minPrice = 5.00, maxPrice = 12.00),
            ProductData(name = "BERUS GIGI", minPrice = 3.00, maxPrice = 8.00)
        )
        "HOME CARE" -> listOf(
            ProductData(name = "SABUN PES", minPrice = 4.00, maxPrice = 7.00),
            ProductData(name = "SABUN SERBUK", minPrice = 8.00, maxPrice = 15.00)
        )
        "BEVERAGE INGREDIENT" -> listOf(
            ProductData(name = "TEH BOH", minPrice = 4.50, maxPrice = 6.50),
            ProductData(name = "KORDIAL F&N", minPrice = 10.00, maxPrice = 14.00)
        )
        "AVAILABLE DRINK" -> listOf(
            ProductData(name = "COCA COLA", minPrice = 2.50, maxPrice = 3.50),
            ProductData(name = "SPRITE", minPrice = 2.50, maxPrice = 3.50)
        )
        else -> listOf(
            ProductData(name = "$itemName - TYPE A", minPrice = 0.0, maxPrice = 0.0),
            ProductData(name = "$itemName - TYPE B", minPrice = 0.0, maxPrice = 0.0)
        )
    }

    var selectedItems by remember { mutableStateOf(listOf<ProductData>()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = itemName, color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary),
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = MaterialTheme.colorScheme.onPrimary)
                    }
                }
            )
        },
        bottomBar = {
            Box(modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surface).padding(16.dp), contentAlignment = Alignment.Center) {
                Button(
                    onClick = {
                        if (selectedItems.isNotEmpty()) {
                            selectedItems.forEach { product ->
                                viewModel.addToCart(product)
                            }
                            navController.navigate("cart_screen")
                        }
                    },
                    modifier = Modifier.fillMaxWidth(0.8f).height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    enabled = selectedItems.isNotEmpty()
                ) {
                    Icon(Icons.Default.ShoppingCart, contentDescription = "Cart", modifier = Modifier.size(20.dp).padding(end = 8.dp))
                    Text(text = "Add to Cart (${selectedItems.size})", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            }
        }
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(1),
            modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(productList) { product ->
                val isSelected = selectedItems.contains(product)

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            selectedItems = if (isSelected) {
                                selectedItems - product
                            } else {
                                selectedItems + product
                            }
                        }
                        .border(
                            width = if (isSelected) 3.dp else 0.dp,
                            color = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent,
                            shape = RoundedCornerShape(12.dp)
                        ),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                        Text(
                            text = product.name,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        PriceRangeBar(minPrice = product.minPrice, maxPrice = product.maxPrice)
                    }
                }
            }
        }
    }
}

@Composable
fun PriceRangeBar(minPrice: Double, maxPrice: Double) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Column(horizontalAlignment = Alignment.Start) {
            Text(
                text = String.format("RM %.2f", minPrice),
                color = Color(0xFF4CAF50),
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            )
            Text(text = "Lower", fontSize = 10.sp, color = Color.Gray)
        }


        Box(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 8.dp)
                .height(8.dp)
                .background(
                    brush = androidx.compose.ui.graphics.Brush.horizontalGradient(
                        colors = listOf(Color(0xFF4CAF50), Color(0xFFF44336))
                    ),
                    shape = RoundedCornerShape(4.dp)
                )
        )


        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = String.format("RM %.2f", maxPrice),
                color = Color(0xFFF44336),
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            )
            Text(text = "Higher", fontSize = 10.sp, color = Color.Gray)
        }
    }
}
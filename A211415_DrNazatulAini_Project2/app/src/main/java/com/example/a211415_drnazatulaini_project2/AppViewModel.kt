package com.example.a211415_drnazatulaini_project2

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

import android.util.Log
import android.widget.Toast

class AppViewModel(application: Application) : AndroidViewModel(application) {
    private val cartDao = AppDatabase.getDatabase(application).cartDao()
    private val firestore = FirebaseFirestore.getInstance()
    private val app = application
    
    val cartItems: Flow<List<ProductData>> = cartDao.getAllItems()

    // Barcode Scan Result State
    private val _scannedProduct = MutableStateFlow<ApiProduct?>(null)
    val scannedProduct: StateFlow<ApiProduct?> = _scannedProduct

    fun addToCart(product: ProductData) {
        viewModelScope.launch {
            try {
                // Save to local Room
                cartDao.insert(product)
                
                // Save to Firebase as a Map (safest way for Firebase)
                val itemMap = hashMapOf(
                    "id" to product.id,
                    "name" to product.name,
                    "minPrice" to product.minPrice,
                    "maxPrice" to product.maxPrice,
                    "timestamp" to com.google.firebase.Timestamp.now()
                )

                firestore.collection("user_carts")
                    .document(product.id)
                    .set(itemMap)
                    .await()
                
                Toast.makeText(app, "Saved to Cart & Firebase!", Toast.LENGTH_SHORT).show()
                Log.d("FirebaseTest", "Success! Saved to Firebase.")
            } catch (e: Exception) {
                Toast.makeText(app, "Local save OK, Firebase error: ${e.message}", Toast.LENGTH_LONG).show()
                Log.e("FirebaseTest", "Error: ${e.message}")
            }
        }
    }

    fun fetchProductByBarcode(barcode: String) {
        viewModelScope.launch {
            try {
                // 1. First, check Firebase for "Real" community prices
                val firebaseDoc = firestore.collection("products").document(barcode).get().await()
                
                if (firebaseDoc.exists()) {
                    val product = ApiProduct(
                        product_name = firebaseDoc.getString("name"),
                        brands = firebaseDoc.getString("brand"),
                        image_url = firebaseDoc.getString("image"),
                        minPrice = firebaseDoc.getDouble("minPrice") ?: 0.0,
                        maxPrice = firebaseDoc.getDouble("maxPrice") ?: 0.0,
                        barcode = barcode,
                        isFromFirebase = true
                    )
                    _scannedProduct.value = product
                } else {
                    // 2. If not in Firebase, fetch from OpenFoodFacts API
                    val response = RetrofitClient.instance.getProductByBarcode(barcode)
                    if (response.status == 1) {
                        val product = response.product
                        if (product != null) {
                            product.barcode = barcode
                            val name = product.product_name?.lowercase() ?: ""
                            
                            // Smart Price Logic based on keywords
                            val (minBase, maxBase) = when {
                                name.contains("drink") || name.contains("water") || name.contains("juice") -> 1.5 to 5.0
                                name.contains("biscuit") || name.contains("snack") || name.contains("bread") -> 2.0 to 8.0
                                name.contains("milk") || name.contains("butter") || name.contains("cheese") -> 5.0 to 18.0
                                name.contains("meat") || name.contains("chicken") || name.contains("fish") -> 10.0 to 25.0
                                name.contains("oil") || name.contains("rice") -> 5.0 to 35.0
                                else -> 3.0 to 15.0 
                            }

                            val seed = barcode.takeLast(5).toLongOrNull() ?: 123L
                            val random = java.util.Random(seed)
                            
                            val basePrice = minBase + random.nextDouble() * (maxBase - minBase)
                            product.minPrice = basePrice
                            product.maxPrice = basePrice * (1.1 + random.nextDouble() * 0.2)
                        }
                        _scannedProduct.value = product
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun submitPriceToFirebase(barcode: String, price: Double) {
        viewModelScope.launch {
            val product = _scannedProduct.value ?: return@launch
            try {
                val docRef = firestore.collection("products").document(barcode)
                val doc = docRef.get().await()

                if (doc.exists()) {
                    val currentMin = doc.getDouble("minPrice") ?: price
                    val currentMax = doc.getDouble("maxPrice") ?: price
                    
                    val newMin = if (price < currentMin) price else currentMin
                    val newMax = if (price > currentMax) price else currentMax
                    
                    docRef.update("minPrice", newMin, "maxPrice", newMax).await()
                } else {
                    val data = hashMapOf(
                        "name" to product.product_name,
                        "brand" to product.brands,
                        "image" to product.image_url,
                        "minPrice" to price,
                        "maxPrice" to price
                    )
                    docRef.set(data).await()
                }
                // Refresh data
                fetchProductByBarcode(barcode)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun clearScannedProduct() {
        _scannedProduct.value = null
    }
}

package com.example.a211415_drnazatulaini_project2

data class BarcodeResponse(
    val product: ApiProduct?,
    val status: Int
)

data class ApiProduct(
    val product_name: String?,
    val brands: String?,
    val image_url: String?,
    var minPrice: Double = 0.0,
    var maxPrice: Double = 0.0,
    var barcode: String = "",
    var isFromFirebase: Boolean = false
)

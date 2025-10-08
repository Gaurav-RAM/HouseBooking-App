package com.example.housebookingapp.Model

import java.io.Serializable

data class ItemsDomain(
    var type: String,
    var title: String,
    var address: String,
    var pickPath: String? = null,   // ✅ made nullable
    var pickUrl: String? = null,    // ✅ stays nullable
    var bed: Int,
    var bath: Int,
    var size: Int,
    var isGarage: Boolean,
    var score: Double,
    var description: String,
    var price: Int
) : Serializable

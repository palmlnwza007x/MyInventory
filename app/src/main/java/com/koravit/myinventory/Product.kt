package com.koravit.myinventory

import java.io.Serializable

data class Product(
    var id: Int = -1,
    var name: String = "",
    var price: Double = 0.0,
    var quantity: Int = 0
) : Serializable
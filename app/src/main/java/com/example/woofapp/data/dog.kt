package com.example.woofapp.data

import androidx.annotation.DrawableRes

data class Dog(
    val name: String,
    val age: Int,
    val breed: String,
    val description: String,
    @DrawableRes val imageRes: Int
)

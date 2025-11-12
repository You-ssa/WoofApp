package com.example.woofapp.data

import com.example.woofapp.R

object SampleData {
    val dogs = listOf(
        Dog(
            name = "Max",
            age = 3,
            breed = "Labrador",
            description = "Max est un chien très affectueux et joueur. Il adore courir au parc et faire des câlins.",
            imageRes = R.drawable.dog1
        ),
        Dog(
            name = "Bella",
            age = 5,
            breed = "Berger Allemand",
            description = "Bella est très intelligente et loyale. Elle aime protéger sa famille.",
            imageRes = R.drawable.dog2
        ),
        Dog(
            name = "Rocky",
            age = 2,
            breed = "Golden Retriever",
            description = "Rocky est plein d’énergie et adore nager. Il s’entend bien avec les enfants.",
            imageRes = R.drawable.dog3
        )
    )
}

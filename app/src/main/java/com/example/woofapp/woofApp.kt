package com.example.woofapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.woofapp.data.SampleData.dogs
import com.example.woofapp.ui.components.DogItem
import com.example.woofapp.R

@Composable
fun WoofApp() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 🔹 En-tête (titre + image)
        item {
            Header()
        }

        // 🔹 Liste des chiens
        items(dogs) { dog ->
            DogItem(dog)
        }
    }
}

@Composable
fun Header() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 80.dp, bottom = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 🔹 Titre de l’application
        Text(
            text = "Woof App 🐾",
            fontSize = 40.sp, // diminué un peu
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(12.dp))

        // 🔹 Image du logo en dessous du titre
        Image(
            painter = painterResource(id = R.drawable.woof),
            contentDescription = "Logo Woof",
            modifier = Modifier
                .size(140.dp)
                .padding(8.dp)
        )
    }
}

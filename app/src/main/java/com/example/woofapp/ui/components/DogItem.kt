package com.example.woofapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.woofapp.data.Dog

@Composable
fun DogItem(dog: Dog) {
    // état pour gérer l’affichage de la description
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { expanded = !expanded }, // clic pour afficher/masquer la description
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 🐶 Image à gauche
            Image(
                painter = painterResource(id = dog.imageRes),
                contentDescription = dog.name,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            // 🧾 Infos à droite
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = dog.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Âge : ${dog.age} ans",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Race : ${dog.breed}",
                    style = MaterialTheme.typography.bodySmall
                )

                // 📝 Description visible seulement après clic
                if (expanded) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = dog.description,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

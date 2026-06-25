package com.example.catalogovideojuegos

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp


val CyberBlack = Color(0xFF0B0B12)
val CyberDark = Color(0xFF15151F)
val NeonCyan = Color(0xFF00F0FF)
val NeonPink = Color(0xFFFF007C)
val NeonYellow = Color(0xFFFCEE09)
val CyberWhite = Color(0xFFE0E0E0)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameCatalogScreen() {
    val myGames = listOf(
        Game("Ni no Kuni", "PlayStation / Switch", R.drawable.ninokuni),
        Game("Alan Wake 2", "PC / PS5", R.drawable.alan),
        Game("Silent Hill 2", "PlayStation 2 / PS5", R.drawable.silent),
        Game("Heavy Rain", "PlayStation 4 / PC", R.drawable.heavy),
        Game("Hollow Knight", "PC / Switch", R.drawable.hollow),
        Game("SOMA", "PC / Consolas", R.drawable.soma),
        Game("Zelda: Tears of the Kingdom", "Nintendo Switch", R.drawable.zelda),
        Game("Amnesia", "PC", R.drawable.amnesia),
        Game("Elden Ring", "PlayStation / Xbox / PC", R.drawable.elden),
        Game("Gris", "Nintendo Switch / PC", R.drawable.gris)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "CATALOGO_DE_VIDEOJUEGOS//",
                        fontFamily = FontFamily.Monospace, 
                        fontWeight = FontWeight.Black,
                        color = NeonYellow
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = CyberBlack)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(CyberBlack)
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            items(myGames) { game ->
                GameCardCyberpunk(game)
            }
        }
    }
}

@Composable
fun GameCardCyberpunk(game: Game) {

    val cardShape = CutCornerShape(topStart = 16.dp, bottomEnd = 16.dp)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.5.dp, NeonCyan, cardShape),
        shape = cardShape,
        colors = CardDefaults.cardColors(containerColor = CyberDark),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            val imageShape = CutCornerShape(topEnd = 16.dp, bottomStart = 16.dp)
            Image(
                painter = painterResource(id = game.imagen),
                contentDescription = "Portada de ${game.title}",
                modifier = Modifier
                    .size(75.dp)
                    .clip(imageShape)
                    .border(2.dp, NeonPink, imageShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = game.title.uppercase(),
                    fontFamily = FontFamily.Monospace,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Black,
                    color = NeonCyan
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "SYS_PLATFORM: ${game.platform}",
                    fontFamily = FontFamily.Monospace,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold,
                    color = CyberWhite.copy(alpha = 0.7f)
                )
            }
        }
    }
}
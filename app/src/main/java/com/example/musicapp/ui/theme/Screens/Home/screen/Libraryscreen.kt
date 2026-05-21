package com.example.musicapp.ui.theme.Screens.Home.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryScreen(navController: NavController) {

    // STATE
    var selectedSong by remember {
        mutableStateOf("No Song Selected")
    }

    // SAMPLE SONGS
    val songs = listOf(
        "Believer",
        "Faded",
        "Shape of You",
        "Levitating",
        "Perfect",
        "Closer",
        "Despacito",
        "Blinding Lights"
    )

    Scaffold(

        bottomBar = {

            NavigationBar {

                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "Home"
                        )
                    }
                )
            }
        }

    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            // MAIN CONTENT
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    bottom = 100.dp
                )
            ) {

                item {

                    Text(
                        text = "Trending Songs",
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.padding(16.dp)
                    )
                }

                item {

                    LazyRow {

                        items(songs) { song ->

                            SongCard(
                                songName = song,
                                onSongClick = {

                                    // UPDATE STATE
                                    selectedSong = song
                                }
                            )
                        }
                    }
                }

                item {

                    Spacer(modifier = Modifier.height(20.dp))
                }

                item {

                    Text(
                        text = "Recommended",
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.padding(16.dp)
                    )
                }

                item {

                    LazyRow {

                        items(songs) { song ->

                            SongCard(
                                songName = song,
                                onSongClick = {

                                    selectedSong = song
                                }
                            )
                        }
                    }
                }
            }

            // MINI PLAYER
            MiniMusicPlayer(
                songName = selectedSong,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 70.dp)
            )
        }
    }
}

@Composable
fun SongCard(
    songName: String,
    onSongClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .padding(8.dp)
            .clickable {

                onSongClick()
            },
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        )
    ) {

        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {

            Box(
                modifier = Modifier
                    .height(120.dp)
                    .fillMaxWidth()
                    .background(Color.LightGray)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = songName,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Artist Name"
            )
        }
    }
}

@Composable
fun MiniMusicPlayer(
    songName: String,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 10.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column {

                Text(
                    text = "Now Playing",
                    fontWeight = FontWeight.Bold
                )

                Text(text = songName)
            }

            Icon(
                imageVector = Icons.Default.PlayArrow,
                contentDescription = "Play"
            )
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun LibraryScreenPreview() {

    LibraryScreen(
        navController = rememberNavController()
    )
}
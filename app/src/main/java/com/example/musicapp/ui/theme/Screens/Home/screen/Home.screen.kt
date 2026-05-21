package com.example.musicapp.ui.theme.Screens.Home.screen

import android.R.attr.name
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.musicapp.navigation.ROUTE_ACCESSIBILITY
import com.example.musicapp.navigation.ROUTE_LIBRARY

@Composable
fun HomeScreen(navController: NavController) {
    var selectedName by remember {
        mutableStateOf("No Name Selected")
    }

    val name = listOf(
        "Denis",
        "Ken",
        "Fredrick",
        "Timothy",
        "Dan",
    )

    Scaffold(
        bottomBar = {}

    ) { paddingValues ->


        Column (modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp)
        ) {
            ScrollableTabBar()


            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    bottom = 100.dp
                )
            ) {
                item {
                    Card(onClick = { navController.navigate(ROUTE_LIBRARY) }) {
                        Text(
                            text = "Library Screen",
                            style = MaterialTheme.typography.headlineSmall,
                            modifier = Modifier.padding(16.dp)
                        )
                    }

                }
                item {
                    Card(onClick = {navController.navigate(ROUTE_ACCESSIBILITY)}) {
                        Text(text = "Accessibility")
                    }
                }

                item {
                    LazyRow() {


                        items(name) { name ->

                            NameCard(
                                nameName = name,
                                onNameClick = {

                                    selectedName = name
                                }
                            )
                        }
                    }
                }
                item {
                    Text(
                        text = "Other Screen",
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.padding(16.dp)
                    )

                }

                item {

                    Card(onClick = {}) {
                        Text(text = "Navigation",
                            style = MaterialTheme.typography.headlineSmall,
                            modifier = Modifier.padding(16.dp)
                        )

                    }
                }
                item {
                    Spacer(modifier = Modifier.height(20.dp))
                    LazyRow() {

                        item {
                            MoreScreens()
                        }
                    }
                }

            }
        }

    }
}



@Composable
fun NameCard(
    nameName: String,
    onNameClick: () -> Unit
){
    Card( modifier = Modifier
        .padding(8.dp)
        .clickable {

            onNameClick()
        },
        ) {
        Column(modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()) {

            Box(   modifier = Modifier
                .height(120.dp)
                .fillMaxWidth()
                .background(Color.Black)
            ) {
                Column() {
                Text(
                    text = nameName,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(text = "Welcome")
            }
            }


        }
    }

}

@Composable
fun MoreScreens(){
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape =  RoundedCornerShape(8.dp)
    ) {
        Text(text = "Screens")
        Box() {
            Row() {
                Card(modifier = Modifier) {
                    Box() {
                        Text(
                            text = "To Media ", modifier = Modifier.padding(10.dp),
                            fontSize = 10.sp
                        )
                    }
                }
                Card() {
                    Box(){}

                    Text(
                        text = "To Settings ", modifier = Modifier.padding(10.dp),
                        fontSize = 10.sp
                    )
                }
                Card() {
                    Box(){
                        Text(
                            text = "To More screens ", modifier = Modifier.padding(10.dp),
                            fontSize = 10.sp
                        )

                    }


                }


            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview(){
    HomeScreen(navController= rememberNavController())
}
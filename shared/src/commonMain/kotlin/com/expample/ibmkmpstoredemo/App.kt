package com.expample.ibmkmpstoredemo

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import org.jetbrains.compose.resources.painterResource

import ibmkmpstoredemo.shared.generated.resources.Res
import ibmkmpstoredemo.shared.generated.resources.compose_multiplatform

@Composable
fun App() {
    MaterialTheme {
        var showContent by remember { mutableStateOf(false) }
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Button(onClick = { showContent = !showContent }) {
                Text("Click me!")
            }
            AnimatedVisibility(showContent) {
                val greeting = remember { Greeting().greet() }
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Image(painterResource(Res.drawable.compose_multiplatform), null)
                    Text("Compose: $greeting")
                }
            }
        }
    }


}


@Composable
@Preview
fun ProductScreen(){
    Card (modifier= Modifier
        .padding(paddingValues = PaddingValues(10.dp)),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 10.dp,
            hoveredElevation = 10.dp,
            pressedElevation = 10.dp,
        )
    ){
        Row() {
            Image(
                painter=painterResource(Res.drawable.compose_multiplatform),
                contentDescription = "Compose Logo",
                modifier= Modifier.size(100.dp),
                contentScale = ContentScale.Fit
            )
            AsyncImage(
                model = "https:",
                contentDescription = "Profile Image",
                modifier= Modifier.clip(CircleShape)
            )
            Spacer(modifier = Modifier.fillMaxHeight().width(10.dp))
        Column (){

        }
        }
    }
}
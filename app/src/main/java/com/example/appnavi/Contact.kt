package com.example.appnavi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import com.example.appnavi.R
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp




@Composable
fun ContactPage(onBackClicked: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize()) {
        CardImage(
            message = "m-tech INDUSTRIES",
            from = "Contact Information",
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            Button (onClick = onBackClicked) {
                Text("Back")
            }
        }
    }
}

@Composable
fun BusinessCard(
    message: String,
    from: String,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,

        modifier = modifier
            .fillMaxSize()
            .padding(10.dp)
    ) {
        //business name
        Text(
            text = message,
            fontSize = 65.sp,
            lineHeight = 100.sp,
            color = Color.Blue,
            textAlign = TextAlign.Center
        )
        //logo image
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = null,
            modifier = Modifier.size(300.dp),
            contentScale = ContentScale.Fit

        )
        //contact info
        Text(
            text = from,
            fontSize = 35.sp,
            lineHeight = 75.sp,
            color = Color.Black,
            textAlign = TextAlign.Center
        )
        Text(
            text = " Name: Matthew Lauria",
            fontSize = 20.sp,
            lineHeight = 25.sp,
            color = Color.DarkGray,
            textAlign = TextAlign.Center
        )
        Text(
            text = "Email: matthew.lauria@cix.csi.cuny.edu",
            fontSize = 20.sp,
            lineHeight = 25.sp,
            color = Color.DarkGray,
            textAlign = TextAlign.Center
        )
        Text(
            text = "Address: 123 Tech Street",
            fontSize = 20.sp,
            lineHeight = 25.sp,
            color = Color.DarkGray,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun CardImage(message: String, from: String, modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.businesscard_background)
    Box(modifier = modifier.fillMaxSize()) {
        Image(
            painter = image,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            contentDescription = null,
            alpha = 0.6F
        )
        BusinessCard(
            message = message,
            from = from,
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun BusinessPreview() {
    CardImage(
        message = "m-tech INDUSTRIES",
        from = "Contact Information"
    )
}
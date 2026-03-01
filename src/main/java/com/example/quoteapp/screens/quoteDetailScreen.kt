package com.example.quoteapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import models.quote

//class quoteDetail {
    //@Preview
    @Composable
    fun quotedetail(quot: quote)
    {
        Box(
            modifier = Modifier.Companion.fillMaxSize(1f)
                .background(
                    Brush.Companion.sweepGradient(
                        colors = listOf(
                            Color(0xFFffffff),
                            Color(0xFFE3E3E3)

                        )
                    )
                ), contentAlignment = Alignment.Center
            )
       {
           Card(elevation = CardDefaults.cardElevation(2.dp),
               colors = CardDefaults.cardColors(containerColor =Color.White),
               modifier = Modifier.padding(32.dp)
           )
           {
               Column(modifier = Modifier.padding(30.dp), verticalArrangement = Arrangement.Center) {
                   Image(
                       imageVector = Icons.Filled.FormatQuote,
                       contentDescription = "",
                       modifier = Modifier.size(40.dp)
                   )
                   Text(text = quot.text,
                       style = MaterialTheme.typography.bodyMedium)
                   Spacer(modifier = Modifier.height(12.dp))
                   Text(text = quot.author,
                       style = MaterialTheme.typography.bodyMedium,
                       fontWeight = FontWeight.Light, modifier = Modifier.padding(0.dp))

               }

           }


        }
    }

//}
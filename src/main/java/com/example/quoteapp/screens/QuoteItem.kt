package com.example.quoteapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import models.quote

//class QuoteItem(quot: quote) {
 //  @Preview
    @Composable
    fun quotelistitem(quot: quote,onclick:(quot: quote)->Unit)
    {
        Card(
            elevation = CardDefaults.cardElevation(6.dp),
            modifier = Modifier.padding(4.dp)
                .clickable{onclick(quot)},
            colors = CardDefaults.cardColors(containerColor =Color.White)

        ) {
            Row(modifier = Modifier.padding(10.dp)) {
                Image(
                   imageVector = Icons.Filled.FormatQuote,
                   colorFilter = ColorFilter.tint(Color.White),
                    contentDescription = "models",
                    modifier = Modifier.rotate(180f)
                        .background(Color.Black)

                )
                Spacer(modifier = Modifier.padding(4.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = quot.text,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(3.dp)
                        )
                    Box(modifier = Modifier.height(1.dp)
                        .fillMaxWidth(0.5f)
                        .background(Color(0xFFEEEEEE)))
                    Text(text = quot.author,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Thin, modifier = Modifier.padding(4.dp))


                }

            }


        }



    }

//}
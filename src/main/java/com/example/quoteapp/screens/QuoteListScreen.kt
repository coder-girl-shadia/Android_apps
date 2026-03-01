package com.example.quoteapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import models.quote

@Composable
fun quotelistscreen(data:Array<quote>, onclick:(quot:quote)-> Unit)
{
    Column() {
        Text(text = "Quotes App",
              textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(1f).
             padding(20.dp))
        quotelist(data=data,onclick)


    }
}
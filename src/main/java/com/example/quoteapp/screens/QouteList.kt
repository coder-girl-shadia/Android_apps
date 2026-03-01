package com.example.quoteapp.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import models.quote


@Composable
fun quotelist(data:Array<quote>,onClick:(quot:quote)->Unit)
{
    LazyColumn(content = {
        items(data){
            quotelistitem(quot=it,onClick)


        }
    })

}
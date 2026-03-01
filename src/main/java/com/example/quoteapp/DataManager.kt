package com.example.quoteapp

import android.content.Context
import androidx.compose.runtime.mutableStateOf
import com.google.gson.Gson
import models.quote

object DataManager {

    var data=emptyArray<quote>()
    var currentQuote:quote?=null
    var isdataLoaded= mutableStateOf(false)
    var currentPage=mutableStateOf(pages.Listing)
    fun LoadAssetsFromFile(context: Context)  //Context = Access pass to Android system + app resources
    {
        val inputStream=context.assets.open("quotes.json")
        val size:Int=inputStream.available()//stores byte size of file
        val buffer=ByteArray(size)//array consisting of numbers which are ascii or utf-8
        inputStream.read(buffer)//puts inputStream data into buffer
        inputStream.close()
        val json=String(buffer, Charsets.UTF_8)
        val gson= Gson()//creating Gson(java library) object
        data=gson.fromJson(json,Array<quote>::class.java)   //Convert JSON → Kotlin Objects
        isdataLoaded.value=true

    }
    fun switchPages(quot: quote?)
    {
        if(currentPage.value== pages.Listing) {
            currentQuote=quot
            currentPage.value = pages.Detail
        }
        else
            currentPage.value= pages.Listing
    }


}
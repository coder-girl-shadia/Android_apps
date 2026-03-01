package com.example.quoteapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.quoteapp.screens.quotedetail
import com.example.quoteapp.screens.quotelist
import com.example.quoteapp.screens.quotelistscreen
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Delay
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() { //github upload
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        CoroutineScope(Dispatchers.IO).launch {  //Run this task in background, not on main UI thread
            //delay(10000)
            DataManager.LoadAssetsFromFile(applicationContext)
        }
        setContent {
          App()


        }
    }
}
@Composable
fun App()
{
    BackHandler() {
        DataManager.switchPages(null)
    }
  if(DataManager.isdataLoaded.value)
  {
      if(DataManager.currentPage.value== pages.Listing) {
          quotelistscreen(data = DataManager.data) {
              DataManager.switchPages(it)

          }
      }
      else
          DataManager.currentQuote?.let{quotedetail(quot=it)}
  }
    else{

      Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize(1f)) {
          Text(text = "Loading...", modifier = Modifier.padding(10.dp),
              style = MaterialTheme.typography.headlineMedium
           )

      }
    }

}
enum class pages {  //fixed constants..are of global types can be accesed any where
    Listing,
    Detail
}



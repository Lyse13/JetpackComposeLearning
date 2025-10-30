package com.example.jetpackcomposemasterclass

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.jetpackcomposemasterclass.animations.LookaheadLayoutAnimations
import com.example.jetpackcomposemasterclass.basic_modifiers.TriangleShape
import com.example.jetpackcomposemasterclass.composition_locals.LocalShape
import com.example.jetpackcomposemasterclass.composition_locals.MyShapedButton
import com.example.jetpackcomposemasterclass.performance.DeferredStateReads
import com.example.jetpackcomposemasterclass.performance.ImageLoading
import com.example.jetpackcomposemasterclass.performance.KeysCustomLayout
import com.example.jetpackcomposemasterclass.performance.LazyListPerformance
import com.example.jetpackcomposemasterclass.performance.MovableContent
import com.example.jetpackcomposemasterclass.performance.MyScreen
import com.example.jetpackcomposemasterclass.performance.OverdrawDemo
import com.example.jetpackcomposemasterclass.performance.main_safety.PhotoPickerScreen
import com.example.jetpackcomposemasterclass.ui.theme.JetpackComposeMasterclassTheme
import com.plcoding.jetpackcomposemasterclass.performance.main_safety.BitmapCompressor

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackComposeMasterclassTheme {
                CompositionLocalProvider(
                    LocalShape provides TriangleShape) {
                    Scaffold(
                        modifier = Modifier.fillMaxSize()
                    ) { innerPadding ->
                        DeferredStateReads(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    JetpackComposeMasterclassTheme {
        Greeting("Android")
    }
}
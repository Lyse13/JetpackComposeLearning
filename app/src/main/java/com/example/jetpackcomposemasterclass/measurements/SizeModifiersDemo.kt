package com.example.jetpackcomposemasterclass.measurements

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jetpackcomposemasterclass.measurements.utility.printConstraints
import com.example.jetpackcomposemasterclass.ui.theme.JetpackComposeMasterclassTheme

@Composable
fun SizeModifiersDemo(modifier: Modifier = Modifier) {
    Row(
        modifier = Modifier
            .height(100.dp)
            .fillMaxSize()
            .background(Color.Red)
    ) {
        Box(
            modifier = Modifier
                .height(100.dp)
                .printConstraints("Before 1. fillMaxWidth")
                .requiredWidth(300.dp)
                .printConstraints("After 1. fillMaxWidth")
                .background(Color.Yellow),
            contentAlignment = Alignment.CenterEnd
        ) {
            Text(text = "Hello world this is a text")
        }
        Box(
            modifier = Modifier
                .height(100.dp)
                .printConstraints("Before 2. fillMaxWidth")
                .requiredWidth(300.dp)
                .printConstraints("After 2. fillMaxWidth")
                .background(Color.Green)
        )
    }
}

@Preview
@Composable
private fun SizeModifiersDemoPreview() {
    JetpackComposeMasterclassTheme {
        SizeModifiersDemo()
    }
}
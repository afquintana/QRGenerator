package com.afquintana.qrgenerator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.afquintana.qrgenerator.presentation.qr.QrGeneratorRoute
import com.afquintana.qrgenerator.presentation.theme.QRGeneratorTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QRGeneratorTheme {
                QrGeneratorRoute()
            }
        }
    }
}

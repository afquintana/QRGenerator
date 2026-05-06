package com.afquintana.qrgenerator.presentation.qr

import android.graphics.Bitmap
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import com.afquintana.qrgenerator.domain.model.QrCodeMatrix

fun QrCodeMatrix.toImageBitmap(): ImageBitmap {
    val colors = IntArray(width * height)
    for (y in 0 until height) {
        for (x in 0 until width) {
            colors[y * width + x] = if (isDark(x, y)) Dark else Light
        }
    }

    return Bitmap.createBitmap(colors, width, height, Bitmap.Config.ARGB_8888).asImageBitmap()
}

private const val Dark = android.graphics.Color.BLACK
private const val Light = android.graphics.Color.WHITE

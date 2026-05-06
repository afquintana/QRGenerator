package com.afquintana.qrgenerator.domain.model

data class QrCodeMatrix(
    val width: Int,
    val height: Int,
    val pixels: BooleanArray
) {
    fun isDark(x: Int, y: Int): Boolean = pixels[y * width + x]

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is QrCodeMatrix) return false
        return width == other.width &&
            height == other.height &&
            pixels.contentEquals(other.pixels)
    }

    override fun hashCode(): Int {
        var result = width
        result = 31 * result + height
        result = 31 * result + pixels.contentHashCode()
        return result
    }
}

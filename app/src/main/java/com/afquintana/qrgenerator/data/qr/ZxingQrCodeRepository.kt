package com.afquintana.qrgenerator.data.qr

import com.afquintana.qrgenerator.domain.model.QrCodeMatrix
import com.afquintana.qrgenerator.domain.repository.QrCodeRepository
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class ZxingQrCodeRepository @Inject constructor() : QrCodeRepository {
    override suspend fun generate(content: String): QrCodeMatrix = withContext(Dispatchers.Default) {
        val hints = mapOf(
            EncodeHintType.CHARACTER_SET to "UTF-8",
            EncodeHintType.ERROR_CORRECTION to ErrorCorrectionLevel.M,
            EncodeHintType.MARGIN to 2
        )
        val bitMatrix = QRCodeWriter().encode(content, BarcodeFormat.QR_CODE, QR_SIZE, QR_SIZE, hints)
        val pixels = BooleanArray(bitMatrix.width * bitMatrix.height)

        for (y in 0 until bitMatrix.height) {
            for (x in 0 until bitMatrix.width) {
                pixels[y * bitMatrix.width + x] = bitMatrix[x, y]
            }
        }

        QrCodeMatrix(
            width = bitMatrix.width,
            height = bitMatrix.height,
            pixels = pixels
        )
    }

    private companion object {
        const val QR_SIZE = 768
    }
}

package com.afquintana.qrgenerator.domain.repository

import com.afquintana.qrgenerator.domain.model.QrCodeMatrix

interface QrCodeRepository {
    suspend fun generate(content: String): QrCodeMatrix
}

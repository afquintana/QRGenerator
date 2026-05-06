package com.afquintana.qrgenerator.domain.usecase

import com.afquintana.qrgenerator.domain.model.QrCodeMatrix
import com.afquintana.qrgenerator.domain.repository.QrCodeRepository
import javax.inject.Inject

class GenerateQrCodeUseCase @Inject constructor(
    private val repository: QrCodeRepository
) {
    suspend operator fun invoke(content: String): Result<QrCodeMatrix> {
        val normalized = content.trim()
        if (normalized.isBlank()) {
            return Result.failure(IllegalArgumentException("QR content cannot be empty"))
        }
        return runCatching { repository.generate(normalized) }
    }
}

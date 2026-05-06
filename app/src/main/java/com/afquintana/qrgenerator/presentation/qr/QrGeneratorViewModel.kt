package com.afquintana.qrgenerator.presentation.qr

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.afquintana.qrgenerator.domain.model.QrCodeMatrix
import com.afquintana.qrgenerator.domain.usecase.GenerateQrCodeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QrGeneratorViewModel @Inject constructor(
    private val generateQrCode: GenerateQrCodeUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(QrGeneratorUiState())
    val uiState: StateFlow<QrGeneratorUiState> = _uiState.asStateFlow()

    fun onContentChanged(value: String) {
        _uiState.update {
            it.copy(
                content = value,
                error = null
            )
        }
    }

    fun generate() {
        val content = _uiState.value.content
        viewModelScope.launch {
            _uiState.update { it.copy(isGenerating = true, error = null) }
            generateQrCode(content)
                .onSuccess { matrix ->
                    _uiState.update {
                        it.copy(
                            isGenerating = false,
                            qrCode = matrix,
                            generationCount = it.generationCount + 1
                        )
                    }
                }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            isGenerating = false,
                            error = QrGeneratorError.EmptyContent.takeIf {
                                throwable is IllegalArgumentException
                            } ?: QrGeneratorError.GenerationFailed
                        )
                    }
                }
        }
    }
}

data class QrGeneratorUiState(
    val content: String = "",
    val qrCode: QrCodeMatrix? = null,
    val isGenerating: Boolean = false,
    val error: QrGeneratorError? = null,
    val generationCount: Int = 0
)

enum class QrGeneratorError {
    EmptyContent,
    GenerationFailed
}

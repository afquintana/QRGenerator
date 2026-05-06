package com.afquintana.qrgenerator.presentation.qr

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.afquintana.qrgenerator.R
import com.afquintana.qrgenerator.presentation.theme.ButtonBlue

@Composable
fun QrGeneratorRoute(
    viewModel: QrGeneratorViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    QrGeneratorScreen(
        uiState = uiState,
        onContentChanged = viewModel::onContentChanged,
        onGenerateClick = viewModel::generate
    )
}

@Composable
fun QrGeneratorScreen(
    uiState: QrGeneratorUiState,
    onContentChanged: (String) -> Unit,
    onGenerateClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .imePadding()
                .padding(horizontal = 20.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Spacer(modifier = Modifier.height(16.dp))
                Header()
                QrPreview(uiState = uiState)
                InputPanel(
                    uiState = uiState,
                    onContentChanged = onContentChanged,
                    onGenerateClick = onGenerateClick
                )
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun Header() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 720.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = stringResource(R.string.screen_title),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = stringResource(R.string.screen_subtitle),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun QrPreview(uiState: QrGeneratorUiState) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 520.dp)
            .sizeIn(minHeight = 280.dp, maxHeight = 520.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
            .padding(18.dp),
        contentAlignment = Alignment.Center
    ) {
        when {
            uiState.isGenerating -> CircularProgressIndicator(color = ButtonBlue)
            uiState.qrCode != null -> {
                val image = remember(uiState.qrCode, uiState.generationCount) {
                    uiState.qrCode.toImageBitmap()
                }
                Image(
                    bitmap = image,
                    contentDescription = stringResource(R.string.qr_preview_description),
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .sizeIn(maxWidth = 430.dp, maxHeight = 430.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Fit
                )
            }
            else -> Text(
                text = stringResource(R.string.empty_state),
                modifier = Modifier.widthIn(max = 360.dp),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun InputPanel(
    uiState: QrGeneratorUiState,
    onContentChanged: (String) -> Unit,
    onGenerateClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 720.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = uiState.content,
            onValueChange = onContentChanged,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.input_label)) },
            placeholder = { Text(stringResource(R.string.input_placeholder)) },
            minLines = 3,
            maxLines = 6,
            isError = uiState.error != null,
            supportingText = {
                uiState.error?.let { error ->
                    Text(
                        text = when (error) {
                            QrGeneratorError.EmptyContent -> stringResource(R.string.error_blank)
                            QrGeneratorError.GenerationFailed -> stringResource(R.string.error_generation)
                        }
                    )
                }
            }
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            Button(
                onClick = onGenerateClick,
                enabled = !uiState.isGenerating,
                modifier = Modifier
                    .height(45.dp)
                    .widthIn(min = 156.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ButtonBlue,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = if (uiState.isGenerating) {
                        stringResource(R.string.generating_button)
                    } else {
                        stringResource(R.string.generate_button)
                    },
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

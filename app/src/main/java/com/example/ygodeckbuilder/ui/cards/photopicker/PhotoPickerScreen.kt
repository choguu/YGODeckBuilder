package com.example.ygodeckbuilder.ui.cards.photopicker

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.imageLoader
import coil.request.ImageRequest
import coil.size.Precision
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.cardinfo.entities.parseCardDescriptions
import com.example.ygodeckbuilder.ui.ObserveActions
import com.example.ygodeckbuilder.ui.cards.components.CARD_ASPECT_RATIO
import com.example.ygodeckbuilder.ui.cards.components.CARD_MAX_HEIGHT_DP
import com.example.ygodeckbuilder.ui.cards.components.CardFlipAnimation
import com.example.ygodeckbuilder.ui.cards.components.YugiohCard
import com.example.ygodeckbuilder.ui.components.ConfirmationDialog
import com.example.ygodeckbuilder.ui.decks.deckpreview.LoadingOverlay
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray200
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray550
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysWhiteOp10
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysWhiteOp5
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun PhotoPickerScreen(viewModel: PhotoPickerViewModel) {
    val viewState = viewModel.vmState

    val permissionsLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions(),
        onResult = { result ->
            if (result.all { it.value }) {
                viewModel.onPermissionGranted()
            }
        }
    )

    val takePictureLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) {
        viewModel.onPhotoTaken(it)
    }

    val nativePickerCallback: MutableState<(uri: String?) -> Unit> = remember {
        mutableStateOf({})
    }
    val nativePickerLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
            nativePickerCallback.value(uri?.toString())
        }

    PhotoPickerScreenContent(
        cardData = viewState.cardData,
        onTakePhotoClicked = viewModel::onTakePhotoClicked,
        onSearchCardClicked = viewModel::onSearchCardClicked,
        onAddCardClicked = viewModel::onAddCardClicked,
    )

    if (viewState.isLoading) {
        LoadingOverlay(
            text = stringResource(R.string.photo_picker_loading_card_label),
            generationProgress = 0.5f,
        )
    }

    viewState.errorMessage?.let { _ ->
        ConfirmationDialog(
            iconRes = R.drawable.ic_close,
            title = stringResource(R.string.photo_picker_error_dialog_title),
            subtitle = stringResource(R.string.photo_picker_error_dialog_message),
            primaryButtonCta = stringResource(R.string.photo_picker_error_dialog_primary_cta),
            secondaryButtonCta = null,
            onDialogConfirmed = viewModel::onErrorDialogDismissed,
            onDialogDismissed = viewModel::onErrorDialogDismissed,
        )
    }

    viewModel.ObserveActions { action ->
        when (action) {
            is PhotoPickerAction.RequestPermissions -> {
                permissionsLauncher.launch(action.permissions)
            }

            PhotoPickerAction.TakePhoto -> {
                viewState.cameraPictureUri?.let { cameraPictureUri ->
                    takePictureLauncher.launch(cameraPictureUri)
                }
            }

            PhotoPickerAction.OpenImagePicker -> {
                nativePickerCallback.value = { uri ->
                    if (uri != null) {
                        viewModel.onImagePickerImageSelected(imageUri = uri)
                    } else {
                        viewModel.onImagePickerDismissed()
                    }
                }
                nativePickerLauncher.launch(
                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                )
            }
        }
    }
}

@Composable
fun PhotoPickerScreenContent(
    cardData: CardData?,
    onTakePhotoClicked: () -> Unit,
    onSearchCardClicked: () -> Unit,
    onAddCardClicked: () -> Unit,
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 15.dp, vertical = 30.dp),
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp),
        ) {
            FloatingActionButton(
                onClick = onTakePhotoClicked,
                containerColor = NeutralsGray550,
                modifier = Modifier.height(75.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.padding(15.dp),
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_camera_flash),
                        contentDescription = null,
                        tint = NeutralsGray200,
                        modifier = Modifier.size(30.dp),
                    )
                    Text(
                        text = stringResource(R.string.photo_picker_take_photo_button_label),
                    )
                }
            }

            FloatingActionButton(
                onClick = onSearchCardClicked,
                containerColor = NeutralsGray550,
                modifier = Modifier.height(75.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.padding(15.dp),
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_search),
                        contentDescription = null,
                        tint = NeutralsGray200,
                        modifier = Modifier.size(25.dp),
                    )
                    Text(
                        text = stringResource(R.string.photo_picker_search_card_button_label),
                    )
                }
            }
        }

        var isFlipped by remember { mutableStateOf(false) }

        LaunchedEffect(cardData?.id) {
            coroutineScope.launch {
                cardData?.id?.let {
                    cardData.cardImages?.first()?.croppedUrl?.let { imageUrl ->
                        val request = ImageRequest.Builder(context)
                            .data(imageUrl)
                            .precision(Precision.EXACT)
                            .build()

                        context.imageLoader.enqueue(request)
                    }
                    isFlipped = false
                    delay(200)
                    isFlipped = true
                }
            }
        }

        CardFlipAnimation(
            isFlipped = isFlipped,
            onClicked = {
                cardData?.id?.let {
                    isFlipped = !isFlipped
                }
            },
            backContent = {
                cardData?.let { card ->
                    card.cardImages?.first()?.croppedUrl?.let { imageUrl ->
                        card.frameType?.let { frameType ->
                            YugiohCard(
                                title = card.name,
                                attribute = card.attribute,
                                typeLine = card.typeline,
                                starLevel = card.starLevel,
                                linkLevel = card.linkLevel,
                                linkArrows = card.linkArrows,
                                scale = card.scale,
                                attackPoints = card.attackPoints,
                                defensePoints = card.defensePoints,
                                race = card.race,
                                croppedImageUrl = imageUrl,
                                parsedDescriptions = card.parseCardDescriptions(),
                                frameType = frameType,
                                modifier = Modifier.height(CARD_MAX_HEIGHT_DP.dp),
                            )
                        }
                    }
                } ?: run {
                    Image(
                        painter = painterResource(id = R.drawable.card_back),
                        contentDescription = null,
                        contentScale = ContentScale.FillBounds,
                        modifier = Modifier
                            .height(CARD_MAX_HEIGHT_DP.dp)
                            .aspectRatio(CARD_ASPECT_RATIO),
                    )
                }

            },
            frontContent = {
                Image(
                    painter = painterResource(id = R.drawable.card_back),
                    contentDescription = null,
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier
                        .height(CARD_MAX_HEIGHT_DP.dp)
                        .aspectRatio(CARD_ASPECT_RATIO),
                )
            },
        )

        FloatingActionButton(
            onClick = cardData?.let { onAddCardClicked } ?: {},
            containerColor = if (cardData == null) OverlaysWhiteOp5 else NeutralsGray550,
            modifier = Modifier.size(100.dp),
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_done),
                contentDescription = null,
                tint = if (cardData == null) OverlaysWhiteOp10 else NeutralsGray200,
                modifier = Modifier.size(50.dp),
            )
        }
    }
}

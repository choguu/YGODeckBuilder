package com.example.ygodeckbuilder.ui.cards.photopicker

import android.Manifest
import android.net.Uri
import android.os.Build
import androidx.lifecycle.viewModelScope
import com.example.ygodeckbuilder.cardinfo.usecases.AddUserCardUseCase
import com.example.ygodeckbuilder.cardinfo.usecases.GetCardDataUseCase
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.navigation.NavigationManager
import com.example.ygodeckbuilder.navigation.screen.CardsScreen
import com.example.ygodeckbuilder.ui.YugiohViewModel
import com.example.ygodeckbuilder.ui.cards.searchcard.CardSearchFlow
import com.example.ygodeckbuilder.uri.DeleteUriUseCase
import com.example.ygodeckbuilder.uri.UriFactory
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import javax.inject.Inject

data class PhotoPickerState(
    val cameraPictureUri: Uri?,
    val cardData: CardData?,
    val isLoading: Boolean,
    val errorMessage: String?,
)

sealed class PhotoPickerAction {
    data class RequestPermissions(val permissions: Array<String>) : PhotoPickerAction()

    data object TakePhoto : PhotoPickerAction()

    data object OpenImagePicker : PhotoPickerAction()
}

@HiltViewModel
class PhotoPickerViewModel @Inject constructor(
    private val addUserCardUseCase: AddUserCardUseCase,
    private val getCardDataUseCase: GetCardDataUseCase,
    private val cardSearchFlow: CardSearchFlow,
    private val deleteUriUseCase: DeleteUriUseCase,
    private val navigationManager: NavigationManager,
    private val uriFactory: UriFactory,
) : YugiohViewModel<PhotoPickerState, PhotoPickerAction>(
    initialState = PhotoPickerState(
        cameraPictureUri = null,
        cardData = null,
        isLoading = false,
        errorMessage = null,
    )
) {

    override fun onInitialState() {
        val permissions = when {
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU -> {
                arrayOf(
                    Manifest.permission.CAMERA,
                    Manifest.permission.READ_MEDIA_IMAGES,
                    Manifest.permission.READ_MEDIA_VIDEO,
                )
            }

            else -> {
                arrayOf(
                    Manifest.permission.CAMERA,
                    Manifest.permission.READ_EXTERNAL_STORAGE,
                    Manifest.permission.WRITE_EXTERNAL_STORAGE,
                )
            }
        }
        sendAction(PhotoPickerAction.RequestPermissions(permissions))

        observeCardSearch()
    }

    private fun observeCardSearch() = viewModelScope.launch {
        cardSearchFlow.selectedCard.distinctUntilChanged().collect { card ->
            vmState = vmState.copy(cardData = card)
        }
    }

    fun onPermissionGranted() {
        // TODO(DOGU) implement
    }

    fun onSearchCardClicked() = viewModelScope.launch {
        navigationManager.navigateTo(CardsScreen.SearchCard)
    }

    fun onTakePhotoClicked() {
        viewModelScope.launch {
            uriFactory.createGalleryImageUri().let {
                vmState = vmState.copy(
                    cameraPictureUri = Uri.parse(it)
                )
                sendAction(PhotoPickerAction.TakePhoto)
            }
        }
    }

    fun onPhotoTaken(photoTaken: Boolean) {
        if (photoTaken) {
            vmState.cameraPictureUri?.let {
                vmState = vmState.copy(
                    isLoading = true,
                )
                onImagePicked(uri = it)
            }
        } else {
            vmState.cameraPictureUri?.let {
                viewModelScope.launch {
                    deleteUriUseCase(it)
                }
            }
        }
    }

    fun onSelectPhotoClicked() {
        viewModelScope.launch {
            uriFactory.createGalleryImageUri().let {
                sendAction(PhotoPickerAction.OpenImagePicker)
            }
        }
    }

    fun onImagePickerImageSelected(imageUri: String) {
        onImagePicked(uri = Uri.parse(imageUri))
    }

    fun onImagePickerDismissed() {

    }

    private fun onImagePicked(uri: Uri) = viewModelScope.launch {
        val cardData = getCardDataUseCase(imageUri = uri)

        vmState = vmState.copy(
            cardData = cardData,
            isLoading = false,
            errorMessage = if (cardData == null) {
                "Failed to detect a card in the provided picture. Please try again."
            } else null
        )
        deleteUriUseCase(uri)
    }

    fun onErrorDialogDismissed() {
        vmState = vmState.copy(
            errorMessage = null,
        )
    }

    fun onAddCardClicked() {
        viewModelScope.launch {
            vmState.cardData?.let {
                addUserCardUseCase(it.id)
            }
            navigationManager.navigateBack()
        }
    }
}

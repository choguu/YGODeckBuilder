package com.example.ygodeckbuilder.uri.internal

import android.content.ContentResolver
import android.net.Uri
import android.os.Build
import android.util.Log
import com.example.ygodeckbuilder.uri.DeleteUriUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import javax.inject.Inject

class DeleteUriUseCaseImpl @Inject constructor(
    private val contentResolver: ContentResolver,
) : DeleteUriUseCase {
    override suspend fun invoke(uri: Uri) {
        withContext(Dispatchers.IO) {
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    contentResolver.delete(uri, null, null) // TODO(DOGU) check issue
                } else {
                    uri.path?.let { File(it).delete() }
                }
            } catch (e: Exception) {
                Log.e("DOGU", "DeleteUriUseCaseImpl failed uri=$uri", e)
            }
        }
    }
}
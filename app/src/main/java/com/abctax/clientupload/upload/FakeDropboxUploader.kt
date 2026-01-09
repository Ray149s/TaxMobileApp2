package com.abctax.clientupload.upload

import android.util.Log
import kotlinx.coroutines.delay
import java.io.File

class FakeDropboxUploader : DropboxUploader {
    override suspend fun upload(localFile: File, dropboxDestinationPath: String): UploadResult {
        return try {
            // Simulate a network call.
            delay(450)
            Log.i("FakeDropboxUploader", "Pretending upload: ${localFile.absolutePath} -> $dropboxDestinationPath")
            UploadResult.Success(remotePath = dropboxDestinationPath)
        } catch (t: Throwable) {
            UploadResult.Failure(message = "Upload failed (stub).", throwable = t)
        }
    }
}


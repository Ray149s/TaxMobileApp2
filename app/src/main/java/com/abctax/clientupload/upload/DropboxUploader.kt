package com.abctax.clientupload.upload

import java.io.File

/**
 * Uploads files to the company's secure Dropbox.
 *
 * NOTE: This app currently ships with a stub implementation so you can wire UI + flows
 * before Dropbox credentials/API are available.
 */
interface DropboxUploader {
    suspend fun upload(
        localFile: File,
        dropboxDestinationPath: String,
    ): UploadResult
}

sealed class UploadResult {
    data class Success(val remotePath: String) : UploadResult()
    data class Failure(val message: String, val throwable: Throwable? = null) : UploadResult()
}


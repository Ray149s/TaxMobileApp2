package com.abctax.clientupload.model

import java.io.File
import java.util.UUID

enum class DocumentType(val displayName: String) {
    DRIVER_LICENSE("Driver License"),
    ID_DOCUMENT("Identification Document"),
    TAX_FORM("Tax Form"),
    SUPPORTING_DOCUMENT("Supporting Document"),
    SIGNATURE("Signature"),
}

data class ClientDocument(
    val id: String = UUID.randomUUID().toString(),
    val type: DocumentType,
    val file: File,
    val createdAtEpochMs: Long = System.currentTimeMillis(),
)


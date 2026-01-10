package com.abctax.clientupload.storage

import android.content.Context
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object AppFiles {
    private val tsFormat = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US)

    fun newImageFile(context: Context, prefix: String): File {
        val dir = File(context.filesDir, "uploads").apply { mkdirs() }
        val name = "${prefix}_${tsFormat.format(Date())}.jpg"
        return File(dir, name)
    }

    fun newSignatureFile(context: Context): File {
        val dir = File(context.filesDir, "uploads").apply { mkdirs() }
        val name = "signature_${tsFormat.format(Date())}.png"
        return File(dir, name)
    }
}


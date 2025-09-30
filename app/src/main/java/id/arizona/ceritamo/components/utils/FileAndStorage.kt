package id.arizona.ceritamo.components.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.OpenableColumns
import android.widget.Toast
import androidx.core.content.FileProvider
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Created by: Muhammad Jafar
 * At: 31.08.25
 * Reach me: 131.powerfull@gmail.com
 */

fun Context.pathFile() =
    File(
        cacheDir,
        "photo_${System.currentTimeMillis()}.webp"
    )

fun Context.getImageFile(image: ByteArray): File {
    val file = pathFile()

    FileOutputStream(file).use { stream ->
        stream.write(image)
    }
    return file
}

fun Context.bitmapToFile(bitmap: Bitmap): File =
    getImageFile(compressImage(bitmap))

fun Context.fileToUri(file: File): Uri =
    FileProvider.getUriForFile(
        this,
        "${packageName}.provider",
        file
    )

suspend fun Context.uriToFile(uri: Uri): File {
    val fileSize = getFileSizeFromUri(uri)

    return when {
        fileSize in 1..1_000_000 -> {
            val file = pathFile()
            contentResolver.openInputStream(uri)!!
                .use { inputStream ->
                    FileOutputStream(file).use { outputStream ->
                        inputStream.copyTo(outputStream)
                    }
                }
            file
        }

        else -> {
            withContext(Dispatchers.Main) {
                Toast.makeText(
                    this@uriToFile,
                    "Image > 1Mb, compressing..",
                    Toast.LENGTH_LONG
                ).show()
            }

            withContext(Dispatchers.IO) {
                val bitmap = decodeSampledBitmapFromUri(uri)
                val imageCompressed = compressImage(bitmap!!)

                return@withContext getImageFile(imageCompressed)
            }
        }
    }
}

fun Context.getFileSizeFromUri(uri: Uri): Long {
    return contentResolver.query(uri, null, null, null, null)
        ?.use { cursor ->
            val sizeIndex = cursor.getColumnIndex(OpenableColumns.SIZE)
            cursor.moveToFirst()
            cursor.getLong(sizeIndex)
        } ?: -1
}

fun compressImage(bitmap: Bitmap): ByteArray {
    val format = Bitmap.CompressFormat.WEBP
    var quality = 100
    val maxSize = 1_000_000
    val stream = ByteArrayOutputStream()

    bitmap.compress(format, quality, stream)
    var result = stream.toByteArray()

    if (result.size <= maxSize) return result

    while (result.size > maxSize && quality > 10) {
        quality -= 5
        stream.reset()
        bitmap.compress(format, quality, stream)
        result = stream.toByteArray()
    }

    return result
}

fun Context.decodeSampledBitmapFromUri(
    uri: Uri,
    reqWidth: Int = 1024,
    reqHeight: Int = 1024,
): Bitmap? {
    val options = BitmapFactory.Options()
        .apply { inJustDecodeBounds = true }

    contentResolver.openInputStream(uri)
        .use { inputStream ->
            BitmapFactory.decodeStream(inputStream, null, options)
        }

    options.inSampleSize = calculateInSampleSize(options, reqWidth, reqHeight)
    options.inJustDecodeBounds = false

    return contentResolver.openInputStream(uri)
        ?.use { inputStream ->
            BitmapFactory.decodeStream(inputStream, null, options)
        }
}

fun calculateInSampleSize(
    options: BitmapFactory.Options,
    reqWidth: Int, reqHeight: Int
): Int {
    val (height: Int, width: Int) =
        options.run { outHeight to outWidth }
    var inSampleSize = 1

    if (height > reqHeight || width > reqWidth) {
        val halfHeight: Int = height / 2
        val halfWidth: Int = width / 2

        while (halfHeight / inSampleSize >= reqHeight
            && halfWidth / inSampleSize >= reqWidth
        ) {
            inSampleSize *= 2
        }
    }
    return inSampleSize
}

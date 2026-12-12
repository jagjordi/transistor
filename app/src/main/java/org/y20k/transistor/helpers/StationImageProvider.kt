/*
 * StationImageProvider.kt
 * Implements the StationImageProvider class
 * A StationImageProvider lets media browsers like Android Auto load station images
 *
 * This file is part of
 * TRANSISTOR - Radio App for Android
 *
 * Copyright (c) 2015-26 - Y20K.org
 * Licensed under the MIT-License
 * http://opensource.org/licenses/MIT
 */


package org.y20k.transistor.helpers

import android.content.ContentProvider
import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.net.Uri
import android.os.ParcelFileDescriptor
import androidx.core.net.toFile
import androidx.core.net.toUri
import org.y20k.transistor.Keys
import org.y20k.transistor.core.Station
import java.io.File
import java.io.FileNotFoundException


/*
 * StationImageProvider class
 *
 * Media browsers run in other apps and cannot read Transistor's files. Sending every station
 * image along with the station list is too heavy for a long list, so the list only carries
 * content:// addresses and the browser fetches the images it actually displays from here.
 * The provider is read-only and serves nothing but files from the station images folder.
 */
class StationImageProvider: ContentProvider() {


    /* Overrides onCreate from ContentProvider */
    override fun onCreate(): Boolean {
        return true
    }


    /* Overrides openFile from ContentProvider */
    override fun openFile(uri: Uri, mode: String): ParcelFileDescriptor {
        if (mode != "r") throw SecurityException("Station images are read-only.")
        val context: Context = context ?: throw FileNotFoundException("No context.")
        val imagesFolder: File = context.getExternalFilesDir(Keys.FOLDER_IMAGES) ?: throw FileNotFoundException("Storage not available.")
        // expected address: content://<authority>/<station uuid>/<file name>
        val segments: List<String> = uri.pathSegments
        if (segments.size != 2) throw FileNotFoundException("Unknown address: $uri")
        val imageFile: File = File(File(imagesFolder, segments[0]), segments[1])
        // never leave the station images folder
        if (!imageFile.canonicalPath.startsWith(imagesFolder.canonicalPath + File.separator) || !imageFile.isFile) {
            throw FileNotFoundException("No station image for: $uri")
        }
        return ParcelFileDescriptor.open(imageFile, ParcelFileDescriptor.MODE_READ_ONLY)
    }


    /* Overrides getType from ContentProvider */
    override fun getType(uri: Uri): String {
        return Keys.MIME_TYPE_JPG
    }


    /* Overrides query from ContentProvider - not supported */
    override fun query(uri: Uri, projection: Array<out String>?, selection: String?, selectionArgs: Array<out String>?, sortOrder: String?): Cursor? {
        return null
    }


    /* Overrides insert from ContentProvider - not supported */
    override fun insert(uri: Uri, values: ContentValues?): Uri? {
        return null
    }


    /* Overrides update from ContentProvider - not supported */
    override fun update(uri: Uri, values: ContentValues?, selection: String?, selectionArgs: Array<out String>?): Int {
        return 0
    }


    /* Overrides delete from ContentProvider - not supported */
    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<out String>?): Int {
        return 0
    }


    companion object {

        /* Returns the content:// address of the image of given station - null if the station has no image file */
        fun getImageUri(context: Context, station: Station, small: Boolean): Uri? {
            // the small image is large enough for a list
            val imageFile: File = (if (small) getImageFile(station.smallImage) else null) ?: getImageFile(station.image) ?: return null
            val stationFolder: String = imageFile.parentFile?.name ?: return null
            return Uri.Builder().apply {
                scheme("content")
                authority("${context.packageName}.stationimages")
                appendPath(stationFolder)
                appendPath(imageFile.name)
                // the address changes with the file - otherwise browsers keep showing a cached image after the user picked a new one
                appendQueryParameter("t", imageFile.lastModified().toString())
            }.build()
        }


        /* Returns the file behind given image location - null if it is not an existing local file */
        private fun getImageFile(imageLocation: String): File? {
            if (!imageLocation.startsWith("file://")) return null
            val imageFile: File = try {
                imageLocation.toUri().toFile()
            } catch (e: Exception) {
                return null
            }
            return if (imageFile.isFile) imageFile else null
        }

    }

}

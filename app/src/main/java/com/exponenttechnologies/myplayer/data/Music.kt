package com.exponenttechnologies.myplayer.data

import android.net.Uri

data class Song(
    val id: String,
    val title: String,
    val artist: String,
    val album: String,
    val duration: Long,
    val albumArtUri: Uri?,
    val resourceId: Int // New field for the audio resource
)

data class Artist(
    val name: String,
    val songs: List<Song>
)

data class Album(
    val name: String,
    val artist: String,
    val songs: List<Song>,
    val albumArtUri: Uri?
)

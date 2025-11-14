package com.exponenttechnologies.myplayer.ui.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.exponenttechnologies.myplayer.data.MusicRepository
import com.exponenttechnologies.myplayer.ui.composables.ArtistListItem

@Composable
fun ArtistsScreen(musicRepository: MusicRepository) {
    val artists = musicRepository.getArtists()
    LazyColumn {
        items(artists) { artist ->
            ArtistListItem(artist = artist, onClick = { /* TODO: Navigate to artist details */ })
        }
    }
}

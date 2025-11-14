package com.exponenttechnologies.myplayer.ui.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.exponenttechnologies.myplayer.data.MusicRepository
import com.exponenttechnologies.myplayer.ui.composables.AlbumListItem

@Composable
fun AlbumsScreen(musicRepository: MusicRepository, navController: NavController) {
    val albums = musicRepository.getAlbums()
    LazyColumn {
        items(albums) { album ->
            AlbumListItem(album = album) {
                navController.navigate("album/${album.name}")
            }
        }
    }
}

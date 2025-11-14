package com.exponenttechnologies.myplayer.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.navigation.NavController
import com.exponenttechnologies.myplayer.data.MusicRepository
import com.exponenttechnologies.myplayer.ui.composables.SongListItem
import com.exponenttechnologies.myplayer.ui.viewmodel.PlayerViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlbumDetailScreen(
    albumName: String,
    musicRepository: MusicRepository,
    playerViewModel: PlayerViewModel,
    navController: NavController
) {
    val album = musicRepository.getAlbumByName(albumName)
    val player by playerViewModel.player.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(album?.name ?: "Album") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues)) {
            album?.let { albumData ->
                LazyColumn(modifier = Modifier.padding(top = 8.dp)) {
                    items(albumData.songs) { song ->
                        SongListItem(song = song) {
                            player?.let { playerInstance ->
                                val mediaMetadata = MediaMetadata.Builder()
                                    .setTitle(song.title)
                                    .setArtist(song.artist)
                                    .build()

                                val mediaItem = MediaItem.Builder()
                                    .setUri("android.resource://com.exponenttechnologies.myplayer/" + song.resourceId)
                                    .setMediaMetadata(mediaMetadata)
                                    .build()

                                playerInstance.setMediaItem(mediaItem)
                                playerInstance.prepare()
                                playerInstance.play()

                                navController.navigate("player")
                            }
                        }
                    }
                }
            }
        }
    }
}

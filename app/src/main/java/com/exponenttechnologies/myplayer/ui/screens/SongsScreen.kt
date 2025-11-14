package com.exponenttechnologies.myplayer.ui.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.media3.common.MediaItem
import com.exponenttechnologies.myplayer.data.MusicRepository
import com.exponenttechnologies.myplayer.ui.composables.SongListItem
import com.exponenttechnologies.myplayer.ui.viewmodel.PlayerViewModel

@Composable
fun SongsScreen(musicRepository: MusicRepository, playerViewModel: PlayerViewModel) {
    val songs = musicRepository.getAllSongs()
    val player by playerViewModel.player.collectAsState()

    LazyColumn {
        items(songs) { song ->
            SongListItem(song = song) {
                player?.let {
                    val mediaItem = MediaItem.fromUri("android.resource://com.exponenttechnologies.myplayer/" + song.resourceId)
                    it.setMediaItem(mediaItem)
                    it.prepare()
                    it.play()
                }
            }
        }
    }
}

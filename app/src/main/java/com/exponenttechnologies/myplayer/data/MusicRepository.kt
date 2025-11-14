package com.exponenttechnologies.myplayer.data

import com.exponenttechnologies.myplayer.R

class MusicRepository {

    private val songs = listOf(
        Song("1", "Bohemian Rhapsody", "Queen", "A Night at the Opera", 355000, null, R.raw.song1),
        Song("2", "Billie Jean", "Michael Jackson", "Thriller", 294000, null, R.raw.song2),
        Song("3", "Smells Like Teen Spirit", "Nirvana", "Nevermind", 301000, null, R.raw.song3),
        Song("4", "Hotel California", "Eagles", "Hotel California", 390000, null, R.raw.song4),
        Song("5", "Rolling in the Deep", "Adele", "21", 228000, null, R.raw.song5),
        Song("6", "Shape of You", "Ed Sheeran", "÷", 233000, null, R.raw.song6),
        Song("7", "Get Lucky", "Daft Punk", "Random Access Memories", 369000, null, R.raw.song7),
        Song("8", "Blank Space", "Taylor Swift", "1989", 231000, null, R.raw.song8)
    )

    fun getAllSongs(): List<Song> = songs

    fun getArtists(): List<Artist> {
        return songs.groupBy { it.artist }.map { (artistName, songs) ->
            Artist(artistName, songs)
        }
    }

    fun getArtistByName(name: String): Artist? {
        return getArtists().find { it.name == name }
    }

    fun getAlbums(): List<Album> {
        return songs.groupBy { it.album }.map { (albumName, songs) ->
            Album(albumName, songs.first().artist, songs, null)
        }
    }

    fun getAlbumByName(name: String): Album? {
        return getAlbums().find { it.name == name }
    }
}

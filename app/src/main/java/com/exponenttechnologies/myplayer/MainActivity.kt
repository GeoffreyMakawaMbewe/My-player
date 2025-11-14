package com.exponenttechnologies.myplayer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Album
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.exponenttechnologies.myplayer.data.MusicRepository
import com.exponenttechnologies.myplayer.ui.composables.NowPlayingBar
import com.exponenttechnologies.myplayer.ui.screens.AlbumDetailScreen
import com.exponenttechnologies.myplayer.ui.screens.AlbumsScreen
import com.exponenttechnologies.myplayer.ui.screens.ArtistDetailScreen
import com.exponenttechnologies.myplayer.ui.screens.ArtistsScreen
import com.exponenttechnologies.myplayer.ui.screens.PlayerScreen
import com.exponenttechnologies.myplayer.ui.screens.SongsScreen
import com.exponenttechnologies.myplayer.ui.theme.MyPlayerTheme
import com.exponenttechnologies.myplayer.ui.viewmodel.PlayerViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private val playerViewModel by viewModels<PlayerViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyPlayerTheme {
                MainScreen(playerViewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(playerViewModel: PlayerViewModel) {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val musicRepository = MusicRepository()
    val context = LocalContext.current
    val player by playerViewModel.player.collectAsState()

    LaunchedEffect(Unit) {
        playerViewModel.connect(context)
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(modifier = Modifier.background(MaterialTheme.colorScheme.surface)) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "MyPlayer", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider()
                }
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.MusicNote, contentDescription = "Songs") },
                    label = { Text("Songs") },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("songs")
                    }
                )
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.Person, contentDescription = "Artists") },
                    label = { Text("Artists") },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("artists")
                    }
                )
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.Album, contentDescription = "Albums") },
                    label = { Text("Albums") },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("albums")
                    }
                )
                 Spacer(modifier = Modifier.weight(1f))
                NavigationDrawerItem(
                    icon = { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Close Drawer") },
                    label = { Text("Close") },
                    selected = false,
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding),
                    onClick = { scope.launch { drawerState.close() } }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("MyPlayer") },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary, titleContentColor = Color.White),
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(imageVector = Icons.Default.Menu, contentDescription = "Menu", tint = Color.White)
                        }
                    }
                )
            },
            bottomBar = {
                if (player?.currentMediaItem != null) {
                    NowPlayingBar(player = player) {
                        navController.navigate("player")
                    }
                }
            },
            containerColor = MaterialTheme.colorScheme.background
        ) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                NavHost(navController = navController, startDestination = "songs") {
                    composable("songs") { SongsScreen(musicRepository, playerViewModel, navController) }
                    composable("artists") { ArtistsScreen(musicRepository, navController) }
                    composable("albums") { AlbumsScreen(musicRepository, navController) }
                    composable("player") { PlayerScreen(playerViewModel) }
                    composable(
                        "album/{albumName}", 
                        arguments = listOf(navArgument("albumName") { type = NavType.StringType })
                    ) {
                        AlbumDetailScreen(
                            albumName = it.arguments?.getString("albumName") ?: "",
                            musicRepository = musicRepository,
                            playerViewModel = playerViewModel,
                            navController = navController
                        )
                    }
                     composable(
                        "artist/{artistName}", 
                        arguments = listOf(navArgument("artistName") { type = NavType.StringType })
                    ) {
                        ArtistDetailScreen(
                            artistName = it.arguments?.getString("artistName") ?: "",
                            musicRepository = musicRepository,
                            playerViewModel = playerViewModel,
                            navController = navController
                        )
                    }
                }
            }
        }
    }
}

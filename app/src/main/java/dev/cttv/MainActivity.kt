package dev.cttv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.cttv.data.ChannelSource
import dev.cttv.ui.CttvApp
import dev.cttv.ui.CttvTheme
import dev.cttv.ui.TelevisionScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        WindowInsetsControllerCompat(window, window.decorView).apply {
            hide(WindowInsetsCompat.Type.systemBars())
            systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }
        setContent {
            CttvTheme {
                CttvApp {
                    var source by rememberSaveable { mutableStateOf(ChannelSource.Default) }
                    key(source) {
                        val catalog: CatalogViewModel = viewModel(key = source.name) {
                            CatalogViewModel(application, source)
                        }
                        val state = catalog.state.collectAsStateWithLifecycle().value
                        TelevisionScreen(state, onRefresh = catalog::refresh, onSourceSelect = { source = it })
                    }
                }
            }
        }
    }
}

package ktk.wishdroid.composedemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import ktk.wishdroid.composedemo.ui.theme.ComposeDemoTheme

/**
 * Entry point. No XML layouts: setContent { } hands the UI over to Compose.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeDemoTheme {
                App()
            }
        }
    }
}

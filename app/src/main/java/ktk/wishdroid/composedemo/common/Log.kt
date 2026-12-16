package ktk.wishdroid.composedemo.common

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect

/** Every log in this app uses this tag. In Logcat, filter with:  tag:debugForComposeDemo */
const val TAG = "debugForComposeDemo"

fun log(message: String) {
    Log.d(TAG, message)
}

/**
 * Put this at the top of any composable to see in Logcat each time it (re)composes.
 *
 * It is `inline`, so it runs as part of the composable that calls it.
 */
@Composable
inline fun LogRecomposition(name: String) {
    SideEffect { log("🔁 $name composed") }
}

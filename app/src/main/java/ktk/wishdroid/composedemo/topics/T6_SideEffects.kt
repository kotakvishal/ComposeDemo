package ktk.wishdroid.composedemo.topics

import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import ktk.wishdroid.composedemo.common.SectionTitle
import ktk.wishdroid.composedemo.common.TopicScreen
import ktk.wishdroid.composedemo.common.log

/*
 * 6. SIDE EFFECTS
 *
 * A composable can run many times, so never start work (network calls, timers) directly in it.
 * Use an effect instead:
 *   LaunchedEffect(key)   → runs a coroutine. It is cancelled when the key changes or the UI goes away.
 *   DisposableEffect(key) → set something up, and clean it up in onDispose { }.
 *
 * Try:
 *  - Start and stop the timer and watch Logcat. Stopping cancels the coroutine.
 *  - Turn the switch on and off and watch for the "added" and "removed" logs.
 *  - Press Back while the timer is running. Is it cancelled?
 */

@Composable
fun SideEffectsTopic(onBack: () -> Unit) {
    TopicScreen("Side Effects", onBack) {
        SectionTitle("LaunchedEffect: a timer")
        TimerExample()

        SectionTitle("DisposableEffect: setup & cleanup")
        DisposableExample()
    }
}

@Composable
private fun TimerExample() {
    var running by remember { mutableStateOf(false) }
    var seconds by remember { mutableIntStateOf(0) }

    // Runs again whenever `running` changes. The previous run is cancelled first.
    LaunchedEffect(running) {
        if (!running) return@LaunchedEffect
        log("⏱ timer started")
        try {
            while (true) {
                delay(1000)
                seconds++
            }
        } finally {
            log("⏱ timer cancelled")
        }
    }

    Text("$seconds s", style = MaterialTheme.typography.headlineMedium)
    Button(onClick = { running = !running }) {
        Text(if (running) "Stop" else "Start")
    }
}

@Composable
private fun DisposableExample() {
    var show by remember { mutableStateOf(true) }
    Switch(checked = show, onCheckedChange = { show = it })
    if (show) {
        Visitor()
    }
}

@Composable
private fun Visitor() {
    DisposableEffect(Unit) {
        log("➕ Visitor added to the screen (e.g. register a listener)")
        onDispose {
            log("➖ Visitor removed from the screen (e.g. unregister the listener)")
        }
    }
    Text("I'm on screen 👋")
}

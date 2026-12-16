package ktk.wishdroid.composedemo.topics

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import ktk.wishdroid.composedemo.common.SectionTitle
import ktk.wishdroid.composedemo.common.TopicScreen
import ktk.wishdroid.composedemo.common.log

/*
 * 3. STATE
 *
 * The UI only changes when STATE changes. For Compose to notice a value, it must be:
 *   - observable → mutableStateOf(...)   (mutableIntStateOf is the version for Int)
 *   - remembered → remember { ... }      (or it is reset every time the UI is redrawn)
 *
 * Tap both buttons and watch Logcat (tag:debugForComposeDemo).
 *
 * Try:
 *  - Rotate the device: the working count resets. Replace remember with rememberSaveable.
 *  - Remove `remember { }` from WorkingCounter (keep mutableIntStateOf(0)). What happens?
 */

@Composable
fun StateTopic(onBack: () -> Unit) {
    TopicScreen("State", onBack) {
        SectionTitle("❌ A plain variable")
        BrokenCounter()

        SectionTitle("✅ remember + mutableStateOf")
        WorkingCounter()
    }
}

@Composable
private fun BrokenCounter() {
    var count = 0 // a normal variable: Compose doesn't watch it
    Button(onClick = {
        count++
        log("❌ BrokenCounter: count = $count, but the screen doesn't change")
    }) {
        Text("Clicked $count times")
    }
}

@Composable
private fun WorkingCounter() {
    var count by remember { mutableIntStateOf(0) }
    Button(onClick = {
        count++
        log("✅ WorkingCounter: count = $count, so the screen updates")
    }) {
        Text("Clicked $count times")
    }
}

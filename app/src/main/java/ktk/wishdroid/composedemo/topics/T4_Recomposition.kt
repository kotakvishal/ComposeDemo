package ktk.wishdroid.composedemo.topics

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import ktk.wishdroid.composedemo.common.LogRecomposition
import ktk.wishdroid.composedemo.common.TopicScreen

/*
 * 4. RECOMPOSITION
 *
 * When state changes, Compose runs the composables that READ that state again.
 * This is called recomposition. Composables whose inputs did not change are SKIPPED.
 *
 * Every composable here logs "🔁 ... composed".
 * Tap "A +1" and check Logcat: Counter A logs, Counter B does not (it was skipped).
 *
 * Try:
 *  - Add a third counter C.
 *  - Write a composable that shows only static text and add LogRecomposition to it.
 *    When does it log?
 */

@Composable
fun RecompositionTopic(onBack: () -> Unit) {
    var a by remember { mutableIntStateOf(0) }
    var b by remember { mutableIntStateOf(0) }

    TopicScreen("Recomposition", onBack) {
        LogRecomposition("Parent screen")
        Counter(label = "A", count = a, onAdd = { a++ })
        Counter(label = "B", count = b, onAdd = { b++ })
    }
}

/** Shows a count and a button. Reused in the ViewModel topic. */
@Composable
fun Counter(label: String, count: Int, onAdd: () -> Unit) {
    LogRecomposition("Counter $label")
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text("$label = $count", Modifier.weight(1f), style = MaterialTheme.typography.headlineSmall)
        Button(onClick = onAdd) { Text("+1") }
    }
}

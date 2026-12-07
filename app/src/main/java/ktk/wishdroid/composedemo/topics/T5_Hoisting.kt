package ktk.wishdroid.composedemo.topics

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import ktk.wishdroid.composedemo.common.LogRecomposition
import ktk.wishdroid.composedemo.common.TopicScreen
import ktk.wishdroid.composedemo.common.log

/*
 * 5. STATE HOISTING
 *
 * Move state UP to a parent so that several composables can share it.
 *   State goes DOWN as a parameter → name
 *   Events go UP as a callback     → onNameChange
 *
 * NameField and WelcomeText don't own any state. HoistingTopic owns it.
 *
 * Try:
 *  - Move `name` inside NameField. WelcomeText can no longer see it. That's why we hoist.
 */

@Composable
fun HoistingTopic(onBack: () -> Unit) {
    var name by remember { mutableStateOf("") } // the state lives HERE, in the parent

    TopicScreen("State Hoisting", onBack) {
        NameField(
            name = name,                         // ⬇ state goes down
            onNameChange = {                     // ⬆ event comes up
                log("⬆ onNameChange(\"$it\")")
                name = it
            },
        )
        WelcomeText(name = name)
    }
}

@Composable
fun NameField(name: String, onNameChange: (String) -> Unit) {
    OutlinedTextField(
        value = name,
        onValueChange = onNameChange,
        label = { Text("Your name") },
        modifier = Modifier.fillMaxWidth(),
    )
}

@Composable
fun WelcomeText(name: String) {
    LogRecomposition("WelcomeText(\"$name\")")
    Text(
        if (name.isBlank()) "Type your name…" else "Welcome, $name! 🎉",
        style = MaterialTheme.typography.headlineSmall,
    )
}

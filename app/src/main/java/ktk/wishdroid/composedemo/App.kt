package ktk.wishdroid.composedemo

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ktk.wishdroid.composedemo.topics.ComposablesTopic
import ktk.wishdroid.composedemo.topics.HoistingTopic
import ktk.wishdroid.composedemo.topics.ListsTopic
import ktk.wishdroid.composedemo.topics.ModifiersTopic
import ktk.wishdroid.composedemo.topics.PlaygroundTopic
import ktk.wishdroid.composedemo.topics.RecompositionTopic
import ktk.wishdroid.composedemo.topics.SideEffectsTopic
import ktk.wishdroid.composedemo.topics.StateTopic
import ktk.wishdroid.composedemo.topics.ViewModelTopic

/** The topics, in teaching order. */
enum class Topic(val title: String, val summary: String) {
    Composables("1. Composables & Layouts", "Functions that describe UI. Column, Row, Box."),
    Modifiers("2. Modifiers", "Padding, background, clicks. Order matters."),
    State("3. State", "remember + mutableStateOf make the UI change."),
    Recomposition("4. Recomposition", "Only the composables that read the changed state run again."),
    Hoisting("5. State Hoisting", "State goes down, events go up."),
    SideEffects("6. Side Effects", "LaunchedEffect and DisposableEffect."),
    Lists("7. Lists", "LazyColumn and why keys matter."),
    ViewModel("8. ViewModel", "Where state should live."),
    Playground("🧑‍💻 Playground", "Your space to experiment."),
}

/**
 * The whole app.
 *
 * Navigation here is just STATE: `currentTopic` decides which screen is shown.
 * Change the state and the screen changes. That is the core idea of Compose: UI = f(state).
 */
@Composable
fun App() {
    var currentTopic by rememberSaveable { mutableStateOf<Topic?>(null) }
    val goBack = { currentTopic = null }

    // The system back button returns to the list instead of closing the app.
    BackHandler(enabled = currentTopic != null) { goBack() }

    when (currentTopic) {
        null -> TopicList(onTopicClick = { currentTopic = it })
        Topic.Composables -> ComposablesTopic(goBack)
        Topic.Modifiers -> ModifiersTopic(goBack)
        Topic.State -> StateTopic(goBack)
        Topic.Recomposition -> RecompositionTopic(goBack)
        Topic.Hoisting -> HoistingTopic(goBack)
        Topic.SideEffects -> SideEffectsTopic(goBack)
        Topic.Lists -> ListsTopic(goBack)
        Topic.ViewModel -> ViewModelTopic(goBack)
        Topic.Playground -> PlaygroundTopic(goBack)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopicList(onTopicClick: (Topic) -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Learn Jetpack Compose") }) }) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Text("Tip: open Logcat and filter with  tag:debugForComposeDemo", style = MaterialTheme.typography.bodySmall)
            }
            items(Topic.entries) { topic ->
                Card(onClick = { onTopicClick(topic) }, modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Text(topic.title, style = MaterialTheme.typography.titleMedium)
                        Text(topic.summary, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

package ktk.wishdroid.composedemo.topics

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import ktk.wishdroid.composedemo.common.LogRecomposition
import ktk.wishdroid.composedemo.common.TopicScreen
import ktk.wishdroid.composedemo.ui.theme.ComposeDemoTheme

/*
 * 🧑‍💻 PLAYGROUND: your own space to experiment.
 *
 * Write composables inside MyPlayground(), then open "Playground" in the app
 * or look at the Preview on the right.
 *
 * Helpers you can use:
 *   log("message")                → prints to Logcat (tag:debugForComposeDemo)
 *   LogRecomposition("MyThing")   → logs every time that composable runs
 */

@Composable
fun PlaygroundTopic(onBack: () -> Unit) {
    TopicScreen("Playground", onBack) {
        MyPlayground()
    }
}

@Composable
fun MyPlayground() {
    LogRecomposition("MyPlayground")
    Text("Start writing your composables here ✨")
}

@Preview(showBackground = true)
@Composable
private fun MyPlaygroundPreview() {
    ComposeDemoTheme { MyPlayground() }
}

package ktk.wishdroid.composedemo.topics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ktk.wishdroid.composedemo.common.SectionTitle
import ktk.wishdroid.composedemo.common.TopicScreen
import ktk.wishdroid.composedemo.ui.theme.ComposeDemoTheme

/*
 * 1. COMPOSABLES & LAYOUTS
 *
 * A composable is a function marked @Composable that describes a piece of UI.
 *   Column → children go top to bottom
 *   Row    → children go left to right
 *   Box    → children are stacked on top of each other
 *
 * Try:
 *  - Add another Greeting("...") call.
 *  - Change a Column into a Row.
 *  - Inside the Box, change Alignment.TopEnd to Alignment.BottomStart.
 */

@Composable
fun ComposablesTopic(onBack: () -> Unit) {
    TopicScreen("Composables & Layouts", onBack) {

        SectionTitle("A composable with a parameter")
        Greeting("Android")
        Greeting("Compose")

        SectionTitle("Column")
        Column {
            Text("One")
            Text("Two")
            Text("Three")
        }

        SectionTitle("Row")
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("One")
            Text("Two")
            Text("Three")
        }

        SectionTitle("Box")
        Box(
            Modifier
                .size(120.dp)
                .background(Color(0xFF7E57C2)),
        ) {
            Text("Center", Modifier.align(Alignment.Center), color = Color.White)
            Text("🔴", Modifier.align(Alignment.TopEnd))
        }
    }
}

/** Our first composable: it takes a name and shows a greeting. */
@Composable
fun Greeting(name: String) {
    Text("Hello, $name!", style = MaterialTheme.typography.headlineSmall)
}

/** A Preview renders a composable in Android Studio without running the app. */
@Preview(showBackground = true)
@Composable
private fun GreetingPreview() {
    ComposeDemoTheme { Greeting("Preview") }
}

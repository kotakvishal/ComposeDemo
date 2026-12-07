package ktk.wishdroid.composedemo.topics

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ktk.wishdroid.composedemo.common.SectionTitle
import ktk.wishdroid.composedemo.common.TopicScreen
import ktk.wishdroid.composedemo.common.log

/*
 * 2. MODIFIERS
 *
 * Modifiers change how a composable looks and behaves: size, padding, background, clicks, shape.
 * They are applied IN ORDER, from top to bottom, so the order matters.
 *
 * Try:
 *  - Predict the result first, then swap .padding() and .background().
 *  - In the clickable box, move .clickable { } below .padding(). Is the touch area smaller?
 *  - Change CircleShape to RoundedCornerShape(16.dp).
 */

private val Purple = Color(0xFF7E57C2)

@Composable
fun ModifiersTopic(onBack: () -> Unit) {
    TopicScreen("Modifiers", onBack) {

        SectionTitle("padding first, then background")
        Text("Hello", Modifier.padding(16.dp).background(Purple), color = Color.White)

        SectionTitle("background first, then padding")
        Text("Hello", Modifier.background(Purple).padding(16.dp), color = Color.White)

        SectionTitle("clickable (tap it and check Logcat)")
        Text(
            "Tap me",
            Modifier
                .background(Purple)
                .clickable { log("👆 Box clicked") }
                .padding(24.dp),
            color = Color.White,
        )

        SectionTitle("clip to a shape")
        Box(
            Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(Purple),
        )
    }
}

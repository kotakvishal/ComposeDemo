package ktk.wishdroid.composedemo.topics

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ktk.wishdroid.composedemo.common.TopicScreen
import ktk.wishdroid.composedemo.common.log

/*
 * 7. LISTS
 *
 * LazyColumn only builds the rows that are visible, so it can handle very long lists.
 * Give each item a stable `key` so Compose can tell the rows apart when the list changes.
 *
 * Try (start with "Use keys" OFF):
 *  - Tick "Apple", then tap "Add to top". The tick jumps to the new row ❌
 *  - Turn "Use keys" ON, tick a row and repeat. The tick stays with its fruit ✅
 */

data class Fruit(val id: Int, val name: String)

@Composable
fun ListsTopic(onBack: () -> Unit) {
    var useKeys by remember { mutableStateOf(false) }
    var fruits by remember {
        mutableStateOf(listOf("Apple", "Banana", "Cherry", "Mango", "Orange").mapIndexed { i, n -> Fruit(i, n) })
    }
    var nextId by remember { mutableIntStateOf(100) }

    TopicScreen("Lists", onBack, scrollable = false) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(checked = useKeys, onCheckedChange = { useKeys = it })
            Text("Use keys", Modifier.padding(start = 8.dp))
        }
        Button(onClick = {
            fruits = listOf(Fruit(nextId, "New fruit $nextId")) + fruits
            log("➕ added 'New fruit $nextId' at the top (keys = $useKeys)")
            nextId++
        }) { Text("Add to top") }

        LazyColumn(Modifier.weight(1f)) {
            if (useKeys) {
                items(fruits, key = { it.id }) { fruit -> FruitRow(fruit) }
            } else {
                items(fruits) { fruit -> FruitRow(fruit) }
            }
        }
    }
}

@Composable
private fun FruitRow(fruit: Fruit) {
    var checked by remember { mutableStateOf(false) } // each row keeps its own state
    Row(
        Modifier
            .fillMaxWidth()
            .clickable { checked = !checked },
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Checkbox(checked = checked, onCheckedChange = { checked = it })
        Text(fruit.name)
    }
}

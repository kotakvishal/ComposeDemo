package ktk.wishdroid.composedemo.topics

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import ktk.wishdroid.composedemo.common.TopicScreen
import ktk.wishdroid.composedemo.common.log

/*
 * 8. VIEWMODEL: where should state live?
 *
 *   remember         → lost when the device rotates
 *   rememberSaveable → survives rotation
 *   ViewModel        → survives rotation, and holds the screen's logic and data
 *
 * Tap each counter a few times, then ROTATE the device. Which ones reset?
 *
 * The flow with a ViewModel:
 *   UI calls viewModel.increment() → the ViewModel updates its state → the UI shows the new value
 */

class CounterViewModel : ViewModel() {
    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> = _count.asStateFlow() // the UI can read it but not change it

    init {
        log("🏗 CounterViewModel created")
    }

    fun increment() {
        _count.value++
        log("ViewModel count = ${_count.value}")
    }

    override fun onCleared() {
        log("🗑 CounterViewModel cleared")
    }
}

@Composable
fun ViewModelTopic(onBack: () -> Unit, viewModel: CounterViewModel = viewModel()) {
    var rememberCount by remember { mutableIntStateOf(0) }
    var saveableCount by rememberSaveable { mutableIntStateOf(0) }
    val viewModelCount by viewModel.count.collectAsStateWithLifecycle()

    TopicScreen("ViewModel", onBack) {
        Text("Tap each one, then rotate the device 🔄")
        Counter(label = "remember", count = rememberCount, onAdd = { rememberCount++ })
        Counter(label = "rememberSaveable", count = saveableCount, onAdd = { saveableCount++ })
        Counter(label = "ViewModel", count = viewModelCount, onAdd = { viewModel.increment() })
    }
}

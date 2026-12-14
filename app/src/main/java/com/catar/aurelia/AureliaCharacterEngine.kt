
package com.catar.aurelia

import androidx.compose.animation.core.*
import androidx.compose.runtime.*
import kotlinx.coroutines.delay

enum class AureliaEmotion {
    NEUTRAL,
    HAPPY,
    SAD,
    ANGRY,
    SHY,
    SURPRISED,
    JEALOUS,
    SLEEPY,
    ROMANTIC
}

enum class AureliaAction {
    IDLE,
    BLINK,
    SPEAKING,
    LISTENING
}

@Stable
class AureliaCharacterState {

    var emotion by mutableStateOf(AureliaEmotion.NEUTRAL)
        private set

    var action by mutableStateOf(AureliaAction.IDLE)
        private set

    var isBlinking by mutableStateOf(false)
        private set

    fun setEmotion(value: AureliaEmotion) {
        emotion = value
    }

    fun setAction(value: AureliaAction) {
        action = value
    }

    fun blink() {
        isBlinking = true
    }

    fun openEyes() {
        isBlinking = false
    }
}

@Composable
fun rememberAureliaCharacterState(): AureliaCharacterState {
    val state = remember { AureliaCharacterState() }

    LaunchedEffect(Unit) {
        while (true) {
            delay((2500L..5000L).random())
            state.blink()
            delay(140)
            state.openEyes()
        }
    }

    return state
}

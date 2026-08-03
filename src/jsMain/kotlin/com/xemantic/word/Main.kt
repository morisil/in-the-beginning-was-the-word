/*
 * Copyright 2026 Kazimierz Pogoda / Xemantic
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.xemantic.word

import kotlinx.browser.document
import kotlinx.browser.window
import org.w3c.dom.HTMLElement

/**
 * The opening words of the story.
 */
const val OPENING = "In the beginning was the word"

/**
 * The duration of the opening animation in milliseconds.
 */
const val OPENING_DURATION = 4000.0

fun main() {
    val stage = document.getElementById("stage") as HTMLElement
    stage.textContent = OPENING
    animate(stage)
}

/**
 * Fades the [element] in over [OPENING_DURATION], so that the animation loop
 * driving the whole story has a visible starting point.
 */
private fun animate(element: HTMLElement) {
    var start = Double.NaN
    fun frame(time: Double) {
        if (start.isNaN()) start = time
        val progress = ((time - start) / OPENING_DURATION).coerceIn(0.0, 1.0)
        element.style.opacity = progress.toString()
        if (progress < 1.0) window.requestAnimationFrame(::frame)
    }
    window.requestAnimationFrame(::frame)
}

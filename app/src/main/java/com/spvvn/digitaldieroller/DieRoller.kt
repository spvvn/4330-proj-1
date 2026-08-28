package com.spvvn.digitaldieroller

import kotlin.random.Random

/** Rolls a standard die and always produces a value from 1 through 6. */
class DieRoller(private val random: Random = Random.Default) {
    fun roll(): Int = random.nextInt(from = 1, until = 7)
}

package com.spvvn.digitaldieroller

import kotlin.random.Random
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DieRollerTest {
    @Test
    fun roll_isAlwaysWithinOneToSix() {
        val dieRoller = DieRoller(Random(1234))

        repeat(100) {
            assertTrue(dieRoller.roll() in 1..6)
        }
    }

    @Test
    fun seededRoller_isRepeatableForTests() {
        assertEquals(DieRoller(Random(99)).roll(), DieRoller(Random(99)).roll())
    }
}

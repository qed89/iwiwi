package com.iwiwi.core.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import kotlin.test.assertFailsWith

class PositionTest {

    @Test
    fun boardCornersHaveCorrectIndices() {
        assertEquals(0, Position(0, 0).toIndex())
        assertEquals(7, Position(7, 0).toIndex())
        assertEquals(56, Position(0, 7).toIndex())
        assertEquals(63, Position(7, 7).toIndex())
    }

    @Test
    fun indexConversionIsReversible() {
        for (index in 0 until Position.CELL_COUNT) {
            val position = Position.fromIndex(index)

            assertEquals(index, position.toIndex())
        }
    }

    @Test
    fun positionsInsideBoardAreValid() {
        assertTrue(Position(0, 0).isOnBoard)
        assertTrue(Position(7, 7).isOnBoard)
        assertTrue(Position(3, 4).isOnBoard)
    }

    @Test
    fun positionsOutsideBoardAreInvalid() {
        assertFalse(Position(-1, 0).isOnBoard)
        assertFalse(Position(8, 0).isOnBoard)
        assertFalse(Position(0, -1).isOnBoard)
        assertFalse(Position(0, 8).isOnBoard)
    }

    @Test
    fun cannotConvertOutsidePositionToIndex() {
        assertFailsWith<IllegalArgumentException> {
            Position(-1, 0).toIndex()
        }
    }

    @Test
    fun cannotCreatePositionFromInvalidIndex() {
        assertFailsWith<IllegalArgumentException> {
            Position.fromIndex(-1)
        }

        assertFailsWith<IllegalArgumentException> {
            Position.fromIndex(64)
        }
    }
}

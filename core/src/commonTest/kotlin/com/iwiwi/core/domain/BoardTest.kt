package com.iwiwi.core.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotEquals
import kotlin.test.assertNull
import kotlin.test.assertSame

class BoardTest {

    private fun createPiece(
        id: String,
        type: PieceType = PieceType.INFANTRY,
        owner: PlayerColor = PlayerColor.BLUE
    ) = PieceState(
        pieceId = PieceId(id),
        type = type,
        owner = owner
    )

    @Test
    fun emptyBoardContains64EmptyCells() {
        val board = Board.empty()

        assertEquals(0, board.occupiedCount())

        for (index in 0 until Position.CELL_COUNT) {
            assertNull(board.pieceAt(index))
        }
    }

    @Test
    fun canPlaceAndReadPiece() {
        val board = Board.empty()
            .withPieceAt(Position(0, 0), createPiece("BLUE_INFANTRY_1"))

        assertEquals(1, board.occupiedCount())
        assertEquals(
            PieceId("BLUE_INFANTRY_1"),
            board.pieceAt(Position(0, 0))?.pieceId
        )
    }

    @Test
    fun originalBoardRemainsUnchanged() {
        val original = Board.empty()

        val updated = original.withPieceAt(
            Position(0, 0),
            createPiece("BLUE_INFANTRY_1")
        )

        assertNull(original.pieceAt(Position(0, 0)))
        assertNotEquals(original, updated)
    }

    @Test
    fun canRemovePiece() {
        val board = Board.empty()
            .withPieceAt(Position(0, 0), createPiece("BLUE_INFANTRY_1"))

        val updated = board.withPieceAt(Position(0, 0), null)

        assertNull(updated.pieceAt(Position(0, 0)))
        assertEquals(0, updated.occupiedCount())
        assertEquals(1, board.occupiedCount())
    }

    @Test
    fun cannotPlaceSamePieceIdTwice() {
        val piece = createPiece("BLUE_INFANTRY_1")

        assertFailsWith<IllegalArgumentException> {
            Board.empty()
                .withPieceAt(Position(0, 0), piece)
                .withPieceAt(Position(1, 0), piece)
        }
    }

    @Test
    fun fromCellsCopiesInputList() {
        val source = MutableList<PieceState?>(
            Position.CELL_COUNT
        ) { null }

        val board = Board.fromCells(source)

        source[0] = createPiece("BLUE_INFANTRY_1")

        assertNull(board.pieceAt(Position(0, 0)))
    }

    @Test
    fun cannotCreateBoardWithWrongSize() {
        assertFailsWith<IllegalArgumentException> {
            Board.fromCells(emptyList())
        }
    }

    @Test
    fun boardsWithSameContentsAreEqual() {
        val piece = createPiece("BLUE_INFANTRY_1")

        val first = Board.empty()
            .withPieceAt(Position(0, 0), piece)

        val second = Board.empty()
            .withPieceAt(Position(0, 0), piece)

        assertEquals(first, second)
        assertEquals(first.hashCode(), second.hashCode())
    }
}

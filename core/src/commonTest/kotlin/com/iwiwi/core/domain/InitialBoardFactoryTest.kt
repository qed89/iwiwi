package com.iwiwi.core.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class InitialBoardFactoryTest {

    private fun allPieces(board: Board): List<PieceState> {
        return (0 until Position.CELL_COUNT)
            .mapNotNull { board.pieceAt(it) }
    }

    @Test
    fun initialBoardContains32Pieces() {
        val board = InitialBoardFactory.create()

        assertEquals(32, board.occupiedCount())
    }

    @Test
    fun eachPlayerHasCorrectPieceComposition() {
        val pieces = allPieces(InitialBoardFactory.create())

        for (color in PlayerColor.entries) {
            val playerPieces = pieces.filter { it.owner == color }

            assertEquals(1, playerPieces.count { it.type == PieceType.PRESIDENT })
            assertEquals(1, playerPieces.count { it.type == PieceType.VICE_PRESIDENT })
            assertEquals(2, playerPieces.count { it.type == PieceType.DRONE_LAUNCHER })
            assertEquals(2, playerPieces.count { it.type == PieceType.DRONE_DEFENSE })
            assertEquals(8, playerPieces.count { it.type == PieceType.INFANTRY })
        }
    }

    @Test
    fun initialMediaPiecesAreNeutral() {
        val mediaPieces = allPieces(InitialBoardFactory.create())
            .filter { it.type == PieceType.MEDIA }

        assertEquals(4, mediaPieces.size)
        assertTrue(mediaPieces.all { it.owner == null })
    }

    @Test
    fun blueBackRankHasCorrectSetup() {
        val board = InitialBoardFactory.create()

        val expected = listOf(
            PieceType.DRONE_DEFENSE,
            PieceType.MEDIA,
            PieceType.DRONE_LAUNCHER,
            PieceType.VICE_PRESIDENT,
            PieceType.PRESIDENT,
            PieceType.DRONE_LAUNCHER,
            PieceType.MEDIA,
            PieceType.DRONE_DEFENSE
        )

        for (file in 0..7) {
            assertEquals(
                expected[file],
                board.pieceAt(Position(file, 0))?.type
            )
        }
    }

    @Test
    fun redBackRankHasCorrectSetup() {
        val board = InitialBoardFactory.create()

        val expected = listOf(
            PieceType.DRONE_DEFENSE,
            PieceType.MEDIA,
            PieceType.DRONE_LAUNCHER,
            PieceType.VICE_PRESIDENT,
            PieceType.PRESIDENT,
            PieceType.DRONE_LAUNCHER,
            PieceType.MEDIA,
            PieceType.DRONE_DEFENSE
        )

        for (file in 0..7) {
            assertEquals(
                expected[file],
                board.pieceAt(Position(file, 7))?.type
            )
        }
    }

    @Test
    fun infantryAreOnCorrectRanks() {
        val board = InitialBoardFactory.create()

        for (file in 0..7) {
            assertEquals(
                PlayerColor.BLUE,
                board.pieceAt(Position(file, 1))?.owner
            )
            assertEquals(
                PieceType.INFANTRY,
                board.pieceAt(Position(file, 1))?.type
            )

            assertEquals(
                PlayerColor.RED,
                board.pieceAt(Position(file, 6))?.owner
            )
            assertEquals(
                PieceType.INFANTRY,
                board.pieceAt(Position(file, 6))?.type
            )
        }
    }

    @Test
    fun allInitialPieceIdsAreUnique() {
        val ids = allPieces(InitialBoardFactory.create())
            .map { it.pieceId }

        assertEquals(ids.size, ids.toSet().size)
    }

    @Test
    fun allInitialPiecesHaveNotMoved() {
        val pieces = allPieces(InitialBoardFactory.create())

        assertTrue(pieces.all { !it.hasMoved })
    }

    @Test
    fun initialPositionsAreCorrect() {
        val board = InitialBoardFactory.create()

        assertEquals(
            PieceType.PRESIDENT,
            board.pieceAt(Position(4, 0))?.type
        )
        assertEquals(
            PlayerColor.BLUE,
            board.pieceAt(Position(4, 0))?.owner
        )

        assertEquals(
            PieceType.PRESIDENT,
            board.pieceAt(Position(4, 7))?.type
        )
        assertEquals(
            PlayerColor.RED,
            board.pieceAt(Position(4, 7))?.owner
        )

        assertNotNull(board.pieceAt(Position(0, 0)))
        assertNull(board.pieceAt(Position(3, 3)))
    }
}

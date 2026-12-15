package com.iwiwi.core.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull
import kotlin.test.assertTrue

class GameStateTest {

    @Test
    fun createsNewGameWithClassicConfiguration() {
        val state = GameState.createNewGame()

        assertEquals(GameRulesConfig.CLASSIC, state.rulesConfig)
        assertEquals(PlayerColor.RED, state.sideToMove)
        assertEquals(GameStatus.IN_PROGRESS, state.status)
        assertNull(state.endReason)
        assertEquals(0, state.actionIndex)
        assertEquals(NegotiationState.INACTIVE, state.negotiationState)
        assertNull(state.enPassantState)
        assertEquals(32, state.board.occupiedCount())
    }

    @Test
    fun createsNewGameWithCustomConfiguration() {
        val state = GameState.createNewGame(
            GameRulesConfig.MAXIMUM_MOBILITY
        )

        assertEquals(
            GameRulesConfig.MAXIMUM_MOBILITY,
            state.rulesConfig
        )
    }

    @Test
    fun initialGameHasRedPresidentAndVicePresident() {
        val state = GameState.createNewGame()

        assertEquals(
            PieceType.PRESIDENT,
            state.board.pieceAt(Position(4, 7))?.type
        )

        assertEquals(
            PieceType.VICE_PRESIDENT,
            state.board.pieceAt(Position(3, 7))?.type
        )
    }

    @Test
    fun initialNegotiationsAreInactive() {
        val state = GameState.createNewGame()

        assertTrue(!state.negotiationState.isActive)
        assertNull(state.negotiationState.initiator)
    }

    @Test
    fun cannotCreateStateWithNegativeActionIndex() {
        assertFailsWith<IllegalArgumentException> {
            GameState(
                board = Board.empty(),
                sideToMove = PlayerColor.RED,
                rulesConfig = GameRulesConfig.CLASSIC,
                status = GameStatus.IN_PROGRESS,
                endReason = null,
                actionIndex = -1,
                negotiationState = NegotiationState.INACTIVE,
                enPassantState = null
            )
        }
    }

    @Test
    fun cannotCreateFinishedGameWithoutEndReason() {
        assertFailsWith<IllegalArgumentException> {
            GameState(
                board = Board.empty(),
                sideToMove = PlayerColor.RED,
                rulesConfig = GameRulesConfig.CLASSIC,
                status = GameStatus.WON_BY_RED,
                endReason = null,
                actionIndex = 1,
                negotiationState = NegotiationState.INACTIVE,
                enPassantState = null
            )
        }
    }

    @Test
    fun cannotCreateInProgressGameWithEndReason() {
        assertFailsWith<IllegalArgumentException> {
            GameState(
                board = Board.empty(),
                sideToMove = PlayerColor.RED,
                rulesConfig = GameRulesConfig.CLASSIC,
                status = GameStatus.IN_PROGRESS,
                endReason = GameEndReason.STALEMATE,
                actionIndex = 0,
                negotiationState = NegotiationState.INACTIVE,
                enPassantState = null
            )
        }
    }

    @Test
    fun negotiationStateRequiresInitiatorWhenActive() {
        assertFailsWith<IllegalArgumentException> {
            NegotiationState(
                isActive = true,
                initiator = null
            )
        }
    }

    @Test
    fun negotiationStateCannotHaveInitiatorWhenInactive() {
        assertFailsWith<IllegalArgumentException> {
            NegotiationState(
                isActive = false,
                initiator = PlayerColor.RED
            )
        }
    }
}

package com.iwiwi.core.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class GameEventTest {

    @Test
    fun pieceMovedStoresAllFields() {
        val pieceId = PieceId("blue-infantry-a2")
        val from = Position(0, 1)
        val to = Position(0, 2)

        val event = GameEvent.PieceMoved(pieceId, from, to)

        assertEquals(pieceId, event.pieceId)
        assertEquals(from, event.from)
        assertEquals(to, event.to)
    }

    @Test
    fun pieceCapturedStoresAllFields() {
        val attackerId = PieceId("blue-infantry-a2")
        val targetId = PieceId("red-infantry-a7")
        val from = Position(0, 1)
        val to = Position(1, 2)

        val event = GameEvent.PieceCaptured(
            attackerId,
            targetId,
            from,
            to
        )

        assertEquals(attackerId, event.attackerId)
        assertEquals(targetId, event.targetId)
        assertEquals(from, event.from)
        assertEquals(to, event.to)
    }

    @Test
    fun launcherAttackPerformedStoresAllFields() {
        val launcherId = PieceId("blue-launcher-c1")
        val targetId = PieceId("red-infantry-f6")
        val launcherPosition = Position(2, 0)
        val targetPosition = Position(5, 3)

        val event = GameEvent.LauncherAttackPerformed(
            launcherId,
            targetId,
            launcherPosition,
            targetPosition
        )

        assertEquals(launcherId, event.launcherId)
        assertEquals(targetId, event.targetId)
        assertEquals(launcherPosition, event.launcherPosition)
        assertEquals(targetPosition, event.targetPosition)
    }

    @Test
    fun infantryRangedAttackPerformedStoresAllFields() {
        val infantryId = PieceId("blue-infantry-e2")
        val targetId = PieceId("red-infantry-e5")
        val infantryPosition = Position(4, 1)
        val targetPosition = Position(4, 4)

        val event = GameEvent.InfantryRangedAttackPerformed(
            infantryId,
            targetId,
            infantryPosition,
            targetPosition
        )

        assertEquals(infantryId, event.infantryId)
        assertEquals(targetId, event.targetId)
        assertEquals(infantryPosition, event.infantryPosition)
        assertEquals(targetPosition, event.targetPosition)
    }

    @Test
    fun enPassantPerformedStoresAllFields() {
        val attackingId = PieceId("blue-infantry-e5")
        val vulnerableId = PieceId("red-infantry-d5")
        val from = Position(4, 4)
        val to = Position(3, 5)
        val capturedPosition = Position(3, 4)

        val event = GameEvent.EnPassantPerformed(
            attackingId,
            vulnerableId,
            from,
            to,
            capturedPosition
        )

        assertEquals(attackingId, event.attackingInfantryId)
        assertEquals(vulnerableId, event.vulnerableInfantryId)
        assertEquals(from, event.from)
        assertEquals(to, event.to)
        assertEquals(capturedPosition, event.capturedPosition)
    }

    @Test
    fun castlingPerformedStoresAllFields() {
        val leaderId = PieceId("blue-president")
        val defenseId = PieceId("blue-defense-h1")

        val leaderFrom = Position(4, 0)
        val leaderTo = Position(6, 0)
        val defenseFrom = Position(7, 0)
        val defenseTo = Position(5, 0)

        val event = GameEvent.CastlingPerformed(
            leaderId,
            defenseId,
            leaderFrom,
            leaderTo,
            defenseFrom,
            defenseTo
        )

        assertEquals(leaderId, event.leaderId)
        assertEquals(defenseId, event.droneDefenseId)
        assertEquals(leaderFrom, event.leaderFrom)
        assertEquals(leaderTo, event.leaderTo)
        assertEquals(defenseFrom, event.defenseFrom)
        assertEquals(defenseTo, event.defenseTo)
    }

    @Test
    fun negotiationStartedStoresAllFields() {
        val triggers = setOf(
            NegotiationTrigger.LEADER_PROXIMITY,
            NegotiationTrigger.INFANTRY_ON_OPPONENT_BACK_RANK
        )

        val event = GameEvent.NegotiationStarted(
            initiator = PlayerColor.RED,
            activeTriggers = triggers
        )

        assertEquals(PlayerColor.RED, event.initiator)
        assertEquals(triggers, event.activeTriggers)
    }

    @Test
    fun negotiationScoreUpdatedStoresBothScores() {
        val event = GameEvent.NegotiationScoreUpdated(
            redScore = 5,
            blueScore = 3
        )

        assertEquals(5, event.redScore)
        assertEquals(3, event.blueScore)
    }

    @Test
    fun negotiationEndedStoresReason() {
        val event = GameEvent.NegotiationEnded(
            NegotiationEndReason.ACTIVE_LEADER_DESTROYED
        )

        assertEquals(
            NegotiationEndReason.ACTIVE_LEADER_DESTROYED,
            event.reason
        )
    }

    @Test
    fun gameFinishedStoresStatusAndReason() {
        val event = GameEvent.GameFinished(
            status = GameStatus.WON_BY_RED,
            endReason = GameEndReason.NEGOTIATION
        )

        assertEquals(GameStatus.WON_BY_RED, event.status)
        assertEquals(
            GameEndReason.NEGOTIATION,
            event.endReason
        )
    }

    @Test
    fun allEventsImplementGameEvent() {
        val events: List<GameEvent> = listOf(
            GameEvent.PieceMoved(
                PieceId("piece-1"),
                Position(0, 1),
                Position(0, 2)
            ),
            GameEvent.PieceCaptured(
                PieceId("piece-2"),
                PieceId("piece-3"),
                Position(0, 1),
                Position(1, 2)
            ),
            GameEvent.LauncherAttackPerformed(
                PieceId("piece-4"),
                PieceId("piece-5"),
                Position(2, 0),
                Position(5, 3)
            ),
            GameEvent.InfantryRangedAttackPerformed(
                PieceId("piece-6"),
                PieceId("piece-7"),
                Position(4, 1),
                Position(4, 4)
            ),
            GameEvent.EnPassantPerformed(
                PieceId("piece-8"),
                PieceId("piece-9"),
                Position(4, 4),
                Position(3, 5),
                Position(3, 4)
            ),
            GameEvent.CastlingPerformed(
                PieceId("piece-10"),
                PieceId("piece-11"),
                Position(4, 0),
                Position(6, 0),
                Position(7, 0),
                Position(5, 0)
            ),
            GameEvent.NegotiationStarted(
                PlayerColor.RED,
                setOf(NegotiationTrigger.LEADER_PROXIMITY)
            ),
            GameEvent.NegotiationScoreUpdated(5, 3),
            GameEvent.NegotiationEnded(
                NegotiationEndReason.TRIGGERS_INACTIVE
            ),
            GameEvent.GameFinished(
                GameStatus.WON_BY_RED,
                GameEndReason.NEGOTIATION
            )
        )

        assertEquals(10, events.size)
        events.forEach { assertIs<GameEvent>(it) }
    }
}

package com.iwiwi.core.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class GameActionTest {

    @Test
    fun movePieceStoresAllFields() {
        val pieceId = PieceId("blue-infantry-a2")
        val from = Position(0, 1)
        val to = Position(0, 2)

        val action = GameAction.MovePiece(
            pieceId = pieceId,
            from = from,
            to = to
        )

        assertEquals(pieceId, action.pieceId)
        assertEquals(from, action.from)
        assertEquals(to, action.to)
    }

    @Test
    fun capturePieceStoresAllFields() {
        val attackerId = PieceId("blue-infantry-a2")
        val targetId = PieceId("red-infantry-a7")
        val from = Position(0, 1)
        val to = Position(1, 2)

        val action = GameAction.CapturePiece(
            attackerId = attackerId,
            targetId = targetId,
            from = from,
            to = to
        )

        assertEquals(attackerId, action.attackerId)
        assertEquals(targetId, action.targetId)
        assertEquals(from, action.from)
        assertEquals(to, action.to)
    }

    @Test
    fun launcherAttackStoresAllFields() {
        val launcherId = PieceId("blue-launcher-c1")
        val targetId = PieceId("red-infantry-f6")
        val from = Position(2, 0)
        val targetPosition = Position(5, 3)

        val action = GameAction.LauncherAttack(
            launcherId = launcherId,
            targetId = targetId,
            from = from,
            targetPosition = targetPosition
        )

        assertEquals(launcherId, action.launcherId)
        assertEquals(targetId, action.targetId)
        assertEquals(from, action.from)
        assertEquals(targetPosition, action.targetPosition)
    }

    @Test
    fun infantryRangedAttackStoresAllFields() {
        val infantryId = PieceId("blue-infantry-e2")
        val targetId = PieceId("red-infantry-e5")
        val from = Position(4, 1)
        val targetPosition = Position(4, 4)

        val action = GameAction.InfantryRangedAttack(
            infantryId = infantryId,
            targetId = targetId,
            from = from,
            targetPosition = targetPosition
        )

        assertEquals(infantryId, action.infantryId)
        assertEquals(targetId, action.targetId)
        assertEquals(from, action.from)
        assertEquals(targetPosition, action.targetPosition)
    }

    @Test
    fun enPassantStoresAllFields() {
        val attackingInfantryId = PieceId("blue-infantry-e5")
        val vulnerableInfantryId = PieceId("red-infantry-d5")
        val from = Position(4, 4)
        val to = Position(3, 5)

        val action = GameAction.EnPassant(
            attackingInfantryId = attackingInfantryId,
            vulnerableInfantryId = vulnerableInfantryId,
            from = from,
            to = to
        )

        assertEquals(attackingInfantryId, action.attackingInfantryId)
        assertEquals(vulnerableInfantryId, action.vulnerableInfantryId)
        assertEquals(from, action.from)
        assertEquals(to, action.to)
    }

    @Test
    fun castleStoresAllFields() {
        val leaderId = PieceId("blue-president")
        val droneDefenseId = PieceId("blue-defense-h1")

        val leaderFrom = Position(4, 0)
        val leaderTo = Position(6, 0)
        val defenseFrom = Position(7, 0)
        val defenseTo = Position(5, 0)

        val action = GameAction.Castle(
            leaderId = leaderId,
            droneDefenseId = droneDefenseId,
            leaderFrom = leaderFrom,
            leaderTo = leaderTo,
            defenseFrom = defenseFrom,
            defenseTo = defenseTo
        )

        assertEquals(leaderId, action.leaderId)
        assertEquals(droneDefenseId, action.droneDefenseId)
        assertEquals(leaderFrom, action.leaderFrom)
        assertEquals(leaderTo, action.leaderTo)
        assertEquals(defenseFrom, action.defenseFrom)
        assertEquals(defenseTo, action.defenseTo)
    }

    @Test
    fun allActionsImplementGameAction() {
        val actions: List<GameAction> = listOf(
            GameAction.MovePiece(
                PieceId("piece-1"),
                Position(0, 1),
                Position(0, 2)
            ),
            GameAction.CapturePiece(
                PieceId("piece-2"),
                PieceId("piece-3"),
                Position(0, 1),
                Position(1, 2)
            ),
            GameAction.LauncherAttack(
                PieceId("piece-4"),
                PieceId("piece-5"),
                Position(2, 0),
                Position(5, 3)
            ),
            GameAction.InfantryRangedAttack(
                PieceId("piece-6"),
                PieceId("piece-7"),
                Position(4, 1),
                Position(4, 4)
            ),
            GameAction.EnPassant(
                PieceId("piece-8"),
                PieceId("piece-9"),
                Position(4, 4),
                Position(3, 5)
            ),
            GameAction.Castle(
                PieceId("piece-10"),
                PieceId("piece-11"),
                Position(4, 0),
                Position(6, 0),
                Position(7, 0),
                Position(5, 0)
            )
        )

        assertEquals(6, actions.size)

        assertIs<GameAction.MovePiece>(actions[0])
        assertIs<GameAction.CapturePiece>(actions[1])
        assertIs<GameAction.LauncherAttack>(actions[2])
        assertIs<GameAction.InfantryRangedAttack>(actions[3])
        assertIs<GameAction.EnPassant>(actions[4])
        assertIs<GameAction.Castle>(actions[5])
    }
}

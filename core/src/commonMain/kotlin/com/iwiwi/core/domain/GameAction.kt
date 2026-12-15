package com.iwiwi.core.domain

sealed interface GameAction {

    data class MovePiece(
        val pieceId: PieceId,
        val from: Position,
        val to: Position
    ) : GameAction

    data class CapturePiece(
        val attackerId: PieceId,
        val targetId: PieceId,
        val from: Position,
        val to: Position
    ) : GameAction

    data class LauncherAttack(
        val launcherId: PieceId,
        val targetId: PieceId,
        val from: Position,
        val targetPosition: Position
    ) : GameAction

    data class InfantryRangedAttack(
        val infantryId: PieceId,
        val targetId: PieceId,
        val from: Position,
        val targetPosition: Position
    ) : GameAction

    data class EnPassant(
        val attackingInfantryId: PieceId,
        val vulnerableInfantryId: PieceId,
        val from: Position,
        val to: Position
    ) : GameAction

    data class Castle(
        val leaderId: PieceId,
        val droneDefenseId: PieceId,
        val leaderFrom: Position,
        val leaderTo: Position,
        val defenseFrom: Position,
        val defenseTo: Position
    ) : GameAction
}

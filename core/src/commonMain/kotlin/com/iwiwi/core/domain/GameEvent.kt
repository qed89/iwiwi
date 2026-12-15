package com.iwiwi.core.domain

sealed interface GameEvent {

    data class PieceMoved(
        val pieceId: PieceId,
        val from: Position,
        val to: Position
    ) : GameEvent

    data class PieceCaptured(
        val attackerId: PieceId,
        val targetId: PieceId,
        val from: Position,
        val to: Position
    ) : GameEvent

    data class LauncherAttackPerformed(
        val launcherId: PieceId,
        val targetId: PieceId,
        val launcherPosition: Position,
        val targetPosition: Position
    ) : GameEvent

    data class InfantryRangedAttackPerformed(
        val infantryId: PieceId,
        val targetId: PieceId,
        val infantryPosition: Position,
        val targetPosition: Position
    ) : GameEvent

    data class EnPassantPerformed(
        val attackingInfantryId: PieceId,
        val vulnerableInfantryId: PieceId,
        val from: Position,
        val to: Position,
        val capturedPosition: Position
    ) : GameEvent

    data class CastlingPerformed(
        val leaderId: PieceId,
        val droneDefenseId: PieceId,
        val leaderFrom: Position,
        val leaderTo: Position,
        val defenseFrom: Position,
        val defenseTo: Position
    ) : GameEvent

    data class NegotiationStarted(
        val initiator: PlayerColor,
        val activeTriggers: Set<NegotiationTrigger>
    ) : GameEvent

    data class NegotiationScoreUpdated(
        val redScore: Int,
        val blueScore: Int
    ) : GameEvent

    data class NegotiationEnded(
        val reason: NegotiationEndReason
    ) : GameEvent

    data class GameFinished(
        val status: GameStatus,
        val endReason: GameEndReason
    ) : GameEvent
}

enum class NegotiationTrigger {
    LEADER_PROXIMITY,
    INFANTRY_ON_OPPONENT_BACK_RANK
}

enum class NegotiationEndReason {
    TRIGGERS_INACTIVE,
    ACTIVE_LEADER_DESTROYED
}

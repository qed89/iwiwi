package com.iwiwi.core.domain

data class EnPassantState(
    val vulnerablePieceId: PieceId,
    val targetPosition: Position,
    val eligiblePlayer: PlayerColor
)
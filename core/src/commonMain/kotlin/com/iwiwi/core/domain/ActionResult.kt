package com.iwiwi.core.domain

data class ActionResult(
    val newState: GameState,
    val acceptedAction: GameAction,
    val events: List<GameEvent>
)
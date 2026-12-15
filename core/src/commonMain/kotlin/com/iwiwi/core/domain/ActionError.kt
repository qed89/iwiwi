package com.iwiwi.core.domain

sealed interface ActionError {

    data object GAME_ALREADY_FINISHED : ActionError
    data object NOT_YOUR_TURN : ActionError
    data object INVALID_ACTION : ActionError
    data object PIECE_NOT_FOUND : ActionError
    data object PIECE_POSITION_MISMATCH : ActionError
    data object ILLEGAL_MOVE : ActionError
    data object ILLEGAL_CAPTURE : ActionError
    data object TARGET_NOT_ALLOWED : ActionError
    data object PATH_BLOCKED : ActionError
    data object CASTLING_NOT_ALLOWED : ActionError
    data object INVALID_EN_PASSANT : ActionError
}
package com.iwiwi.core.domain

data class GameState(
    val board: Board,
    val sideToMove: PlayerColor,
    val rulesConfig: GameRulesConfig,
    val status: GameStatus,
    val endReason: GameEndReason?,
    val actionIndex: Int,
    val negotiationState: NegotiationState,
    val enPassantState: EnPassantState?
) {
    init {
        require(actionIndex >= 0) {
            "Action index cannot be negative"
        }

        require(
            (status == GameStatus.IN_PROGRESS) == (endReason == null)
        ) {
            "Game end reason must be present exactly when the game has ended"
        }
    }

    companion object {
        fun createNewGame(
            config: GameRulesConfig = GameRulesConfig.CLASSIC
        ): GameState {
            return GameState(
                board = InitialBoardFactory.create(),
                sideToMove = PlayerColor.RED,
                rulesConfig = config,
                status = GameStatus.IN_PROGRESS,
                endReason = null,
                actionIndex = 0,
                negotiationState = NegotiationState.INACTIVE,
                enPassantState = null
            )
        }
    }
}
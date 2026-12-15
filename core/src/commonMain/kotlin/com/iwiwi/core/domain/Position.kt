package com.iwiwi.core.domain

data class Position(
    val file: Int,
    val rank: Int
) {
    val isOnBoard: Boolean
        get() = file in 0..7 && rank in 0..7

    fun toIndex(): Int {
        require(isOnBoard) {
            "Position is outside the board: $this"
        }

        return rank * BOARD_SIZE + file
    }

    companion object {
        const val BOARD_SIZE = 8
        const val CELL_COUNT = BOARD_SIZE * BOARD_SIZE

        fun fromIndex(index: Int): Position {
            require(index in 0 until CELL_COUNT) {
                "Invalid board index: $index"
            }

            return Position(
                file = index % BOARD_SIZE,
                rank = index / BOARD_SIZE
            )
        }
    }
}

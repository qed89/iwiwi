package com.iwiwi.core.domain

class Board private constructor(
    private val cells: List<PieceState?>
) {

    init {
        require(cells.size == Position.CELL_COUNT) {
            "Board must contain exactly ${Position.CELL_COUNT} cells"
        }

        val pieceIds = cells.filterNotNull().map { it.pieceId }

        require(pieceIds.distinct().size == pieceIds.size) {
            "Each PieceId must be unique on the board"
        }
    }

    fun pieceAt(position: Position): PieceState? {
        return cells[position.toIndex()]
    }

    fun pieceAt(index: Int): PieceState? {
        require(index in 0 until Position.CELL_COUNT) {
            "Invalid board index: $index"
        }

        return cells[index]
    }

    fun withPieceAt(
        position: Position,
        piece: PieceState?
    ): Board {
        val updatedCells = cells.toMutableList()
        updatedCells[position.toIndex()] = piece

        return Board(updatedCells)
    }

    fun occupiedCount(): Int {
        return cells.count { it != null }
    }

    companion object {

        fun empty(): Board {
            return Board(List(Position.CELL_COUNT) { null })
        }

        fun fromCells(cells: List<PieceState?>): Board {
            require(cells.size == Position.CELL_COUNT) {
                "Board must contain exactly ${Position.CELL_COUNT} cells"
            }

            return Board(cells.toList())
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Board) return false

        return cells == other.cells
    }

    override fun hashCode(): Int {
        return cells.hashCode()
    }
}

package com.iwiwi.core.domain

object InitialBoardFactory {

    fun create(): Board {
        val cells = MutableList<PieceState?>(
            Position.CELL_COUNT
        ) { null }

        fun place(
            file: Int,
            rank: Int,
            color: PlayerColor,
            type: PieceType,
            id: String
        ) {
            val position = Position(file, rank)

            cells[position.toIndex()] = PieceState(
                pieceId = PieceId(id),
                type = type,
                owner = if (type == PieceType.MEDIA) null else color
            )
        }

        val backRank = listOf(
            PieceType.DRONE_DEFENSE,
            PieceType.MEDIA,
            PieceType.DRONE_LAUNCHER,
            PieceType.VICE_PRESIDENT,
            PieceType.PRESIDENT,
            PieceType.DRONE_LAUNCHER,
            PieceType.MEDIA,
            PieceType.DRONE_DEFENSE
        )

        for (color in PlayerColor.entries) {
            val backRankIndex = if (color == PlayerColor.BLUE) 0 else 7
            val infantryRank = if (color == PlayerColor.BLUE) 1 else 6

            val prefix = color.name

            for (file in 0..7) {
                val pieceType = backRank[file]
                val fileLetter = ('A' + file)

                place(
                    file = file,
                    rank = backRankIndex,
                    color = color,
                    type = pieceType,
                    id = "${prefix}_${pieceType.name}_${fileLetter}${backRankIndex + 1}"
                )

                place(
                    file = file,
                    rank = infantryRank,
                    color = color,
                    type = PieceType.INFANTRY,
                    id = "${prefix}_INFANTRY_${fileLetter}${infantryRank + 1}"
                )
            }
        }

        return Board.fromCells(cells)
    }
}

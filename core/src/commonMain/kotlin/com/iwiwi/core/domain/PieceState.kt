package com.iwiwi.core.domain

data class PieceState(
    val pieceId: PieceId,
    val type: PieceType,
    val owner: PlayerColor?,
    val hasMoved: Boolean = false
) {
    init {
        require(type == PieceType.MEDIA || owner != null) {
            "Only Media can have a null owner"
        }
    }
}

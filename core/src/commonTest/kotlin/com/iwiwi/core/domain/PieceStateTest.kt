package com.iwiwi.core.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class PieceStateTest {

    @Test
    fun mediaCanHaveNullOwner() {
        val media = PieceState(
            pieceId = PieceId("MEDIA_1"),
            type = PieceType.MEDIA,
            owner = null
        )

        assertEquals(null, media.owner)
    }

    @Test
    fun mediaCanHavePlayerOwner() {
        val media = PieceState(
            pieceId = PieceId("MEDIA_1"),
            type = PieceType.MEDIA,
            owner = PlayerColor.RED
        )

        assertEquals(PlayerColor.RED, media.owner)
    }

    @Test
    fun nonMediaMustHaveOwner() {
        assertFailsWith<IllegalArgumentException> {
            PieceState(
                pieceId = PieceId("RED_INFANTRY_1"),
                type = PieceType.INFANTRY,
                owner = null
            )
        }
    }
}

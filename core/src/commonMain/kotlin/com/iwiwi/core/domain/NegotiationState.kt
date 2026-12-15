package com.iwiwi.core.domain

data class NegotiationState(
    val isActive: Boolean,
    val initiator: PlayerColor?
) {
    init {
        require(isActive == (initiator != null)) {
            "Active negotiations must have an initiator, inactive negotiations must not"
        }
    }

    companion object {
        val INACTIVE = NegotiationState(
            isActive = false,
            initiator = null
        )
    }
}
package com.iwiwi.core.domain

data class GameRulesConfig(
    val rulesVersion: String,
    val presidentGeometry: LeaderGeometry,
    val vicePresidentGeometry: LeaderGeometry
) {
    init {
        require(rulesVersion.isNotBlank()) {
            "Rules version cannot be blank"
        }
    }

    companion object {
        const val CURRENT_RULES_VERSION = "1.0"

        val CLASSIC = GameRulesConfig(
            rulesVersion = CURRENT_RULES_VERSION,
            presidentGeometry = LeaderGeometry.KING,
            vicePresidentGeometry = LeaderGeometry.KING
        )

        val MOBILE_VICE_PRESIDENT = GameRulesConfig(
            rulesVersion = CURRENT_RULES_VERSION,
            presidentGeometry = LeaderGeometry.KING,
            vicePresidentGeometry = LeaderGeometry.QUEEN
        )

        val MOBILE_PRESIDENT = GameRulesConfig(
            rulesVersion = CURRENT_RULES_VERSION,
            presidentGeometry = LeaderGeometry.QUEEN,
            vicePresidentGeometry = LeaderGeometry.KING
        )

        val MAXIMUM_MOBILITY = GameRulesConfig(
            rulesVersion = CURRENT_RULES_VERSION,
            presidentGeometry = LeaderGeometry.QUEEN,
            vicePresidentGeometry = LeaderGeometry.QUEEN
        )
    }
}

package com.iwiwi.core.domain

import kotlin.test.Test
import kotlin.test.assertEquals

class GameRulesConfigTest {

    @Test
    fun classicConfigurationIsCorrect() {
        assertEquals(LeaderGeometry.KING, GameRulesConfig.CLASSIC.presidentGeometry)
        assertEquals(LeaderGeometry.KING, GameRulesConfig.CLASSIC.vicePresidentGeometry)
    }

    @Test
    fun mobileVicePresidentConfigurationIsCorrect() {
        assertEquals(LeaderGeometry.KING, GameRulesConfig.MOBILE_VICE_PRESIDENT.presidentGeometry)
        assertEquals(LeaderGeometry.QUEEN, GameRulesConfig.MOBILE_VICE_PRESIDENT.vicePresidentGeometry)
    }

    @Test
    fun mobilePresidentConfigurationIsCorrect() {
        assertEquals(LeaderGeometry.QUEEN, GameRulesConfig.MOBILE_PRESIDENT.presidentGeometry)
        assertEquals(LeaderGeometry.KING, GameRulesConfig.MOBILE_PRESIDENT.vicePresidentGeometry)
    }

    @Test
    fun maximumMobilityConfigurationIsCorrect() {
        assertEquals(LeaderGeometry.QUEEN, GameRulesConfig.MAXIMUM_MOBILITY.presidentGeometry)
        assertEquals(LeaderGeometry.QUEEN, GameRulesConfig.MAXIMUM_MOBILITY.vicePresidentGeometry)
    }

    @Test
    fun allConfigurationsUseCurrentRulesVersion() {
        val configs = listOf(
            GameRulesConfig.CLASSIC,
            GameRulesConfig.MOBILE_VICE_PRESIDENT,
            GameRulesConfig.MOBILE_PRESIDENT,
            GameRulesConfig.MAXIMUM_MOBILITY
        )

        assertEquals(
            setOf(GameRulesConfig.CURRENT_RULES_VERSION),
            configs.map { it.rulesVersion }.toSet()
        )
    }
}

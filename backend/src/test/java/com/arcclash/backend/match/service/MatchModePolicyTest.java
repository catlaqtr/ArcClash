package com.arcclash.backend.match.service;

import com.arcclash.backend.game.match.MatchMode;
import org.junit.jupiter.api.Test;

import java.util.EnumSet;

import static org.assertj.core.api.Assertions.assertThat;

class MatchModePolicyTest {

    @Test
    void quickDuelAndChampionshipCanBeCreatedSinceE8() {
        MatchModePolicy policy = new MatchModePolicy();

        assertThat(policy.isSupported(MatchMode.QUICK_DUEL)).isTrue();
        assertThat(policy.isSupported(MatchMode.CHAMPIONSHIP)).isTrue();
        assertThat(policy.isSupported(null)).isFalse();
    }

    @Test
    void aNarrowedPolicyRefusesTheOtherModes() {
        MatchModePolicy quickDuelOnly = new MatchModePolicy(EnumSet.of(MatchMode.QUICK_DUEL));

        assertThat(quickDuelOnly.isSupported(MatchMode.CHAMPIONSHIP)).isFalse();
        assertThat(quickDuelOnly.isSupported(MatchMode.QUICK_DUEL)).isTrue();
    }
}

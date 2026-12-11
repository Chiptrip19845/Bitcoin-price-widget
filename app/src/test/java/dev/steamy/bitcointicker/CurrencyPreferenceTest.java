package dev.steamy.bitcointicker;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public final class CurrencyPreferenceTest {
    @Test
    public void invalidOrMissingValueDefaultsToBoth() {
        assertEquals(CurrencyPreference.BOTH, CurrencyPreference.fromStored(null));
        assertEquals(CurrencyPreference.BOTH, CurrencyPreference.fromStored("unknown"));
    }

    @Test
    public void storedValuesRoundTrip() {
        for (CurrencyPreference preference : CurrencyPreference.values()) {
            assertEquals(preference, CurrencyPreference.fromStored(preference.name()));
        }
    }

    @Test
    public void cyclesBothUsdFirstEurUsd() {
        assertEquals(CurrencyPreference.BOTH_USD_FIRST, CurrencyPreference.BOTH.next());
        assertEquals(CurrencyPreference.EUR, CurrencyPreference.BOTH_USD_FIRST.next());
        assertEquals(CurrencyPreference.USD, CurrencyPreference.EUR.next());
        assertEquals(CurrencyPreference.BOTH, CurrencyPreference.USD.next());
    }

    @Test
    public void bothVariantsShowBothCurrencies() {
        assertTrue(CurrencyPreference.BOTH.showsBoth());
        assertTrue(CurrencyPreference.BOTH_USD_FIRST.showsBoth());
        assertFalse(CurrencyPreference.EUR.showsBoth());
        assertFalse(CurrencyPreference.USD.showsBoth());
    }

    @Test
    public void primaryCurrencyMatchesPreference() {
        assertEquals(ChartCurrency.EUR, CurrencyPreference.BOTH.primary());
        assertEquals(ChartCurrency.USD, CurrencyPreference.BOTH_USD_FIRST.primary());
        assertEquals(ChartCurrency.EUR, CurrencyPreference.EUR.primary());
        assertEquals(ChartCurrency.USD, CurrencyPreference.USD.primary());
    }
}

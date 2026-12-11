package dev.steamy.bitcointicker;

enum CurrencyPreference {
    EUR,
    USD,
    /** Both currencies, EUR selected first. Stored name kept for backwards compatibility. */
    BOTH,
    /** Both currencies, USD selected first. */
    BOTH_USD_FIRST;

    static CurrencyPreference fromStored(String value) {
        if (value != null) {
            try {
                return valueOf(value);
            } catch (IllegalArgumentException ignored) {
                // Fall through to the backwards-compatible default.
            }
        }
        return BOTH;
    }

    /** Whether both currencies are shown and the user can switch between them. */
    boolean showsBoth() {
        return this == BOTH || this == BOTH_USD_FIRST;
    }

    /** The currency that is selected first when the app opens. */
    ChartCurrency primary() {
        return this == USD || this == BOTH_USD_FIRST ? ChartCurrency.USD : ChartCurrency.EUR;
    }

    CurrencyPreference next() {
        switch (this) {
            case BOTH:
                return BOTH_USD_FIRST;
            case BOTH_USD_FIRST:
                return EUR;
            case EUR:
                return USD;
            default:
                return BOTH;
        }
    }
}

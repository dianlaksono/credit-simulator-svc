package com.bcadigital.credit.util;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class CurrencyFormatter {
    private static final DecimalFormat formatter;

    static {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("id", "ID"));
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        formatter = new DecimalFormat("#,##0.00", symbols);
    }

    public static String formatCurrency(double value) {
        return "Rp " + formatter.format(value);
    }

    public static String formatPercentage(double value) {
        return String.format(Locale.US, "%.1f%%", value);
    }
}

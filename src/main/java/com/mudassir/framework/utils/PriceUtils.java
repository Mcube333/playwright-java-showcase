package com.mudassir.framework.utils;

public final class PriceUtils {

    private PriceUtils() {
    }

    /** "$14.15" -> 1415 (cents, for exact integer arithmetic) */
    public static int parseCents(String text) {
        String cleaned = text.replaceAll("[^0-9.]", "");
        if (cleaned.isEmpty()) {
            throw new IllegalArgumentException("No price found in: '" + text + "'");
        }
        double value = Double.parseDouble(cleaned);
        return (int) Math.round(value * 100);
    }
}

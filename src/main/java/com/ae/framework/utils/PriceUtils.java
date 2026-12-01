package com.ae.framework.utils;

/**
 * Parses currency strings like "Rs. 500" or "Rs. 1,500" into integer amounts for cart math assertions.
 */
public final class PriceUtils {

    private PriceUtils() {
    }

    public static int parseAmount(String priceText) {
        if (priceText == null || priceText.isBlank()) {
            throw new IllegalArgumentException("Price text is empty");
        }
        String digitsOnly = priceText.replaceAll("[^0-9]", "");
        if (digitsOnly.isEmpty()) {
            throw new IllegalArgumentException("No numeric amount found in: " + priceText);
        }
        return Integer.parseInt(digitsOnly);
    }
}

package com.ae.framework.utils;

import java.util.UUID;

/**
 * Generates unique test emails and user details so parallel runs never clash on registration.
 */
public final class RandomData {

    private RandomData() {
    }

    public static String uniqueEmail(String prefix) {
        String shortId = UUID.randomUUID().toString().substring(0, 8);
        return prefix + "." + shortId + "@example-qa.test";
    }

    public static String uniqueName() {
        return "Suresh_" + UUID.randomUUID().toString().substring(0, 5);
    }
}

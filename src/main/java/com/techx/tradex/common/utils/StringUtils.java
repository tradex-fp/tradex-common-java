package com.techx.tradex.common.utils;

public class StringUtils {
    public static boolean isEmpty(String input) {
        return input == null || input.isEmpty();
    }

    public static boolean isNotEmpty(String input) {
        return !isEmpty(input);
    }

    public static String getDisplayName(String firstName, String lastName) {
        if (isEmpty(firstName)) {
            return isEmpty(lastName)? null : lastName;
        } else {
            return isEmpty(lastName)? firstName : String.format("%s %s", lastName, firstName);
        }
    }
}

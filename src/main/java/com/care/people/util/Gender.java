package com.care.people.util;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum Gender {
    M,F,Others;

    @JsonCreator
    public static Gender fromValue(String value) {
        return switch (value.toUpperCase()) {
            case "M" -> M;
            case "F" -> F;
            case "OTHER" -> Others;
            default -> throw new IllegalArgumentException(
                    "Invalid gender value: must be 'M', 'F', or 'OTHER'");
        };
    }
}

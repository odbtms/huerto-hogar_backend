package com.huerto_hogar.huerto.hogar.model;

import com.fasterxml.jackson.annotation.JsonValue;

public enum Theme {
    LIGHT("light"),
    DARK("dark");

    private final String value;

    Theme(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    public static Theme fromValue(String value) {
        for (Theme theme : values()) {
            if (theme.value.equalsIgnoreCase(value)) {
                return theme;
            }
        }
        throw new IllegalArgumentException("Tema no válido: " + value);
    }
}

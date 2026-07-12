package com.comviva.ems.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Arrays;

public enum Department {

    ENGINEERING("Engineering"),
    HR("HR"),
    FINANCE("Finance"),
    SALES("Sales"),
    MARKETING("Marketing"),
    QA("QA"),
    DEVOPS("DevOps"),
    SUPPORT("Support"),
    ADMINISTRATION("Administration"),
    OPERATIONS("Operations");

    private final String value;

    Department(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Department fromValue(String value) {

        return Arrays.stream(values())
                .filter(v ->
                        v.getValue().equalsIgnoreCase(value)
                                || v.name().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Invalid department : " + value));
    }
}



package com.comviva.ems.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Arrays;

public enum EmployeeStatus {

    ACTIVE("Active"),
    INACTIVE("Inactive"),
    PROBATION("Probation"),
    ON_LEAVE("On Leave"),
    RESIGNED("Resigned"),
    TERMINATED("Terminated");

    private final String value;

    EmployeeStatus(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static EmployeeStatus fromValue(String value) {

        return Arrays.stream(values())
                .filter(v ->
                        v.getValue().equalsIgnoreCase(value)
                                || v.name().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Invalid status : " + value));
    }
}

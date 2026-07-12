package com.comviva.ems.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Arrays;

public enum Designation {

    SOFTWARE_ENGINEER("Software Engineer"),
    JAVA_DEVELOPER("Java Developer"),
    SENIOR_JAVA_DEVELOPER("Senior Java Developer"),
    LEAD_JAVA_DEVELOPER("Lead Java Developer"),
    TECHNICAL_LEAD("Technical Lead"),
    ARCHITECT("Architect"),
    QA_ENGINEER("QA Engineer"),
    QA_LEAD("QA Lead"),
    DEVOPS_ENGINEER("DevOps Engineer"),
    HR_EXECUTIVE("HR Executive"),
    HR_MANAGER("HR Manager"),
    FINANCE_ANALYST("Finance Analyst"),
    PROJECT_MANAGER("Project Manager"),
    BUSINESS_ANALYST("Business Analyst"),
    SYSTEM_ADMINISTRATOR("System Administrator");

    private final String value;

    Designation(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Designation fromValue(String value) {

        return Arrays.stream(values())
                .filter(v ->
                        v.getValue().equalsIgnoreCase(value)
                                || v.name().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Invalid designation : " + value));
    }
}

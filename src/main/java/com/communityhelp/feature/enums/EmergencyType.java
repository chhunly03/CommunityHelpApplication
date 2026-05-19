package com.communityhelp.feature.enums;

import lombok.Getter;

@Getter
public enum EmergencyType {

    MEDICAL("Medical Emergency"),

    FIRE("Fire Emergency"),

    FLOOD("Flood Disaster"),

    FOOD_SUPPORT("Food Support"),

    BLOOD_DONATION("Blood Donation"),

    MISSING_PERSON("Missing Person");

    private final String label;

    EmergencyType(String label) {

        this.label = label;
    }

}
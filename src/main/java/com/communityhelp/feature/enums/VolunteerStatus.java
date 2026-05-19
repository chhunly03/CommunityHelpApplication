package com.communityhelp.feature.enums;

import lombok.Getter;

@Getter
public enum VolunteerStatus {

    ACCEPTED("Accepted"),

    DECLINED("Declined"),

    ARRIVED("Arrived"),

    COMPLETED("Completed"),

    ON_THE_WAY("On The Way");

    private final String label;

    VolunteerStatus(String label) {

        this.label = label;
    }

}
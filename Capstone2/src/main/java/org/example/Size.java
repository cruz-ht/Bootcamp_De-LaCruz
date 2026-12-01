package org.example;

public enum Size {
    SMALL ("Small"),
    MEDIUM ("Medium"),
    LARGE ("Large");

    private final String displayName;

    //displayed by both drink and icecream ! avoids repetition
    Size(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

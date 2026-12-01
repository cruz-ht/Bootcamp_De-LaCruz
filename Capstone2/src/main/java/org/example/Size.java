package org.example;

public enum Size {
    SMALL ("Small (4 OZ)"),
    MEDIUM ("Medium (8 OZ)"),
    LARGE ("Large (12 OZ)");

    private final String displayName;

    Size(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

/** Enum pentru Sex
 * @author Popa Mihai
 * @version 10 Decembrie 2024
 */

package com.example.farmarcie.utils;


public enum Sex {
    M("m"), F("f");

    private final String value;

    Sex(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static Sex fromString(String sex) {
        for (Sex s : Sex.values()) {
            if (s.getValue().equalsIgnoreCase(sex)) {
                return s;
            }
        }
        throw new IllegalArgumentException("No enum constant for value: " + sex);
    }

    @Override
    public String toString() {
        switch(this) {
            case M: return "m";
            case F: return "f";
            default: throw new IllegalArgumentException();
        }
    }
}

package com.example.app.enums;

public enum CompareOperation {

    MORE_THAN("moreThan"),
    LESS_THAN("lessThan"),
    EQUAL("equal");

    private  String value;

    CompareOperation(String value) {
        this.value=value;
    }

    @Override
    public String toString() {
        return value;
    }
}

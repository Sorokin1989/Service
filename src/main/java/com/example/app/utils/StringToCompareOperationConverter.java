package com.example.app.utils;

import com.example.app.enums.CompareOperation;
import org.springframework.stereotype.Component;
import org.springframework.core.convert.converter.Converter;

@Component
public class StringToCompareOperationConverter implements Converter<String, CompareOperation> {

    @Override
    public CompareOperation convert(String source) {
        if (source == null || source.isEmpty()) {
            throw new IllegalArgumentException("Operation is required");
        }

        for (CompareOperation operation : CompareOperation.values()) {
            if (operation.toString().equalsIgnoreCase(source)) {
                return operation;
            }
        }

        throw new IllegalArgumentException(
                "Invalid operation: " + source + ". Allowed: moreThan, lessThan, equal"
        );
    }
}
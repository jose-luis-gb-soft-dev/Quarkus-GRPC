package com.ejemplo.chat.infrastructure.adapters.in.grpc.validators;

import io.grpc.Status;
import java.util.regex.Pattern;

public class RequestStringValidators {

    private static final Pattern UUID_PATTERN = 
        Pattern.compile("^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$");

    public static void validateUuid(String fieldName, String value) {
        if (value == null || value.isBlank() || !UUID_PATTERN.matcher(value).matches()) {
            throw Status.INVALID_ARGUMENT
                .withDescription("El campo '" + fieldName + "' debe ser un UUID válido")
                .asRuntimeException();
        }
    }
}
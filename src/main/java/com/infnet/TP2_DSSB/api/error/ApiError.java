package com.infnet.TP2_DSSB.api.error;

import java.time.Instant;
import java.util.Map;

public record ApiError(
        Instant timestamp,
        int status,
        String error,
        String path,
        Map<String, String> fields
) {
    public static ApiError of(int status, String error, String path) {
        return new ApiError(Instant.now(), status, error, path, null);
    }
    public static ApiError ofValidation(int status, String path, Map<String,String> fields) {
        return new ApiError(Instant.now(), status, "Validation failed", path, fields);
    }
}

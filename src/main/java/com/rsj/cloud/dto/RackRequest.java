package com.rsj.cloud.dto;

import jakarta.validation.constraints.*;

public record RackRequest(
        @NotBlank(message = "Rack name is required") String name,
        @NotBlank(message = "Location is required") String location,
        @Min(value = 1, message = "Capacity must be at least 1") int capacity
) {}
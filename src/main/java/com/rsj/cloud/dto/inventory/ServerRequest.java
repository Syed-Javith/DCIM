package com.rsj.cloud.dto.inventory;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ServerRequest(
        @NotBlank(message = "Hostname is required") String hostname,
        @Min(1) int cpuCores,
        @Min(1) int memoryGB,
        @Min(1) int diskGB,
        @NotNull(message = "Rack ID is required") Long rackId,
        Long hostServerId,
        @NotNull(message = "type is required")  String type
) {}
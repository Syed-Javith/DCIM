package com.rsj.cloud.dto.inventory;

import java.util.ArrayList;
import java.util.List;

public record ServerResponse(
        Long id,
        String hostname,
        int cpuCores,
        int memoryGB,
        int diskGB,
        Long rackId,
        String rackName,
        List<ServerResponse> guestServers
) {
    public ServerResponse(Long id, String hostname, int cpuCores, int memoryGB, int diskGB, Long rackId, String rackName) {
        this(id, hostname, cpuCores, memoryGB, diskGB, rackId, rackName, null);
    }
}
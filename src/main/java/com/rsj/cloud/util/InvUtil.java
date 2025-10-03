package com.rsj.cloud.util;

import com.rsj.cloud.dto.inventory.ServerResponse;
import com.rsj.cloud.factory.InventoryFactory;
import com.rsj.cloud.model.inventory.PhysicalServer;
import com.rsj.cloud.model.inventory.Server;
import org.apache.catalina.core.ApplicationContext;


import java.util.List;
import java.util.stream.Collectors;

public class InvUtil {

    private ApplicationContext context;

    public static enum HOST_TYPE {
        KVM, CN_HOST, STORAGE_SERVER
    }

    public enum SERVER_TYPE {
        PHYSICAL_SERVER,
        VM,
        CONTAINER;
    }

    public static ServerResponse toResponse(Server s) {
        if (s instanceof PhysicalServer ps) {
            return new ServerResponse(
                    s.getId(), s.getHostname(), s.getCpuCores(), s.getMemoryGB(), s.getDiskGB(),
                    s.getRack().getId(), s.getRack().getName(), ps.getGuestServers().stream().map(InvUtil::toResponse).toList()
            );
        }
        return new ServerResponse(
                s.getId(), s.getHostname(), s.getCpuCores(), s.getMemoryGB(), s.getDiskGB(),
                s.getRack().getId(), s.getRack().getName()
        );
    }

    public static List<ServerResponse> toResponse(List<? extends Server> servers) {
        return servers.stream().map(InvUtil::toResponse).collect(Collectors.toList());
    }
}

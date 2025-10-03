package com.rsj.cloud.service.impl;

import com.rsj.cloud.dto.inventory.ServerRequest;
import com.rsj.cloud.dto.inventory.ServerResponse;
import com.rsj.cloud.service.ServerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContainerService implements ServerService {
    @Override
    public ServerResponse createServer(ServerRequest request) {
        return null;
    }

    @Override
    public ServerResponse getServer(Long id) {
        return null;
    }

    @Override
    public List<ServerResponse> getServersByRack(Long rackId) {
        return List.of();
    }

    @Override
    public void deleteServer(Long id) {

    }

    @Override
    public List<ServerResponse> getServers() {
        return List.of();
    }
}

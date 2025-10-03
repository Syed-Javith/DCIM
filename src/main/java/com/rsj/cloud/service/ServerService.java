package com.rsj.cloud.service;

import com.rsj.cloud.dto.inventory.ServerRequest;
import com.rsj.cloud.dto.inventory.ServerResponse;
import com.rsj.cloud.model.inventory.Server;

import java.util.List;

public interface ServerService {
    ServerResponse createServer(ServerRequest request);
    ServerResponse getServer(Long id);
    List<ServerResponse> getServersByRack(Long rackId);
    void deleteServer(Long id);
    List<ServerResponse> getServers();
}
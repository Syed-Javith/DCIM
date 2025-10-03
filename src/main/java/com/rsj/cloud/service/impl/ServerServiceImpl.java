package com.rsj.cloud.service.impl;

import com.rsj.cloud.dto.inventory.ServerRequest;
import com.rsj.cloud.dto.inventory.ServerResponse;
import com.rsj.cloud.model.inventory.PhysicalServer;
import com.rsj.cloud.model.inventory.Rack;
import com.rsj.cloud.model.inventory.Server;
import com.rsj.cloud.repository.RackRepository;
import com.rsj.cloud.repository.ServerRepository;
import com.rsj.cloud.repository.inventory.PhysicalServerRepository;
import com.rsj.cloud.service.ServerService;
import com.rsj.cloud.util.InvUtil;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServerServiceImpl implements ServerService {

    private final PhysicalServerRepository serverRepo;
    private final RackRepository rackRepo;

    @Override
    public ServerResponse createServer(ServerRequest request) {
        Rack rack = rackRepo.findById(request.rackId())
                .orElseThrow(() -> new EntityNotFoundException("Rack not found"));

        PhysicalServer server = (PhysicalServer) Server.builder()
                .hostname(request.hostname())
                .cpuCores(request.cpuCores())
                .memoryGB(request.memoryGB())
                .diskGB(request.diskGB())
                .rack(rack)
                .build();

        return InvUtil.toResponse(serverRepo.save(server));
    }

    @Override
    public ServerResponse getServer(Long id) {
        return InvUtil.toResponse(serverRepo.findById(id).orElseThrow(() -> new EntityNotFoundException("No Server found.")));
    }

    @Override
    public List<ServerResponse> getServersByRack(Long rackId) {
        return serverRepo.findByRackId(rackId).stream()
                .map(InvUtil::toResponse).toList();
    }

    @Override
    public void deleteServer(Long id) {
        serverRepo.deleteById(id);
    }

    @Override
    public List<ServerResponse> getServers() {
        return serverRepo.findAll().stream().map(InvUtil::toResponse).toList();
    }

}

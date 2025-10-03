package com.rsj.cloud.service.impl;

import com.rsj.cloud.dto.inventory.ServerRequest;
import com.rsj.cloud.dto.inventory.ServerResponse;
import com.rsj.cloud.exception.BusinessLogicException;
import com.rsj.cloud.model.inventory.PhysicalServer;
import com.rsj.cloud.model.inventory.Rack;
import com.rsj.cloud.model.inventory.Server;
import com.rsj.cloud.model.inventory.VirtualServer;
import com.rsj.cloud.repository.RackRepository;
import com.rsj.cloud.repository.inventory.PhysicalServerRepository;
import com.rsj.cloud.repository.inventory.VMRepository;
import com.rsj.cloud.service.ServerService;
import com.rsj.cloud.util.InvUtil;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class VMService implements ServerService {

    private final VMRepository vmRepository;
    private final PhysicalServerRepository psRepository;
    private final RackRepository rackRepository;

    @Override
    public ServerResponse createServer(ServerRequest request) {
        Rack rack = rackRepository.findById(request.rackId())
                .orElseThrow(() -> new EntityNotFoundException("Rack not found"));

        Optional<PhysicalServer> physicalServer = psRepository.findById(request.hostServerId());
        if (!physicalServer.isPresent()) {
            throw new BusinessLogicException("Physical server not found");
        }
        VirtualServer virtualServer = (VirtualServer) Server.builder()
                .hostname(request.hostname())
                .cpuCores(request.cpuCores())
                .memoryGB(request.memoryGB())
                .diskGB(request.diskGB())
                .rack(rack)
                .build();
        virtualServer.setHostServer(physicalServer.get());
        virtualServer.setCpuPinned(false);
        virtualServer.setCpuGroup(0);
        vmRepository.save(virtualServer);
        return InvUtil.toResponse(virtualServer);
    }

    @Override
    public ServerResponse getServer(Long id) {
        return InvUtil.toResponse(vmRepository.findById(id).orElseThrow(EntityNotFoundException::new));
    }

    @Override
    public List<ServerResponse> getServersByRack(Long rackId) {
        return InvUtil.toResponse(vmRepository.findAll());
    }

    @Override
    public void deleteServer(Long id) {
        vmRepository.deleteById(id);
    }

    @Override
    public List<ServerResponse> getServers() {
        return psRepository.findAll().stream().map(InvUtil::toResponse).toList();
    }
}

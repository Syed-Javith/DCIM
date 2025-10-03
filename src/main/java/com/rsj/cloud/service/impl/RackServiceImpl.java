package com.rsj.cloud.service.impl;

import com.rsj.cloud.audit.annotations.Monitorable;
import com.rsj.cloud.dto.RackRequest;
import com.rsj.cloud.dto.RackResponse;
import com.rsj.cloud.model.inventory.Rack;
import com.rsj.cloud.repository.RackRepository;
import com.rsj.cloud.service.RackService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RackServiceImpl implements RackService {

    private final RackRepository rackRepo;

    @Override
    public RackResponse createRack(RackRequest request) {
        Rack rack = Rack.builder()
                .name(request.name())
                .location(request.location())
                .capacity(request.capacity())
                .build();
        return toResponse(rackRepo.save(rack));
    }

    @Override
    public RackResponse getRack(Long id) {
        return toResponse(rackRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Rack not found")));
    }

    @Override
    @Monitorable
    public List<RackResponse> getAllRacks() {
        return rackRepo.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public RackResponse updateRack(Long id, RackRequest request) {
        Rack rack = rackRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Rack not found"));

        rack.setName(request.name());
        rack.setLocation(request.location());
        rack.setCapacity(request.capacity());

        return toResponse(rackRepo.save(rack));
    }

    @Override
    public void deleteRack(Long id) {
        rackRepo.deleteById(id);
    }

    private RackResponse toResponse(Rack rack) {
        return new RackResponse(rack.getId(), rack.getName(), rack.getLocation(), rack.getCapacity());
    }
}

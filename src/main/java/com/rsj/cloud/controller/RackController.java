package com.rsj.cloud.controller;

import com.rsj.cloud.audit.annotations.Loggable;
import com.rsj.cloud.dto.RackRequest;
import com.rsj.cloud.dto.RackResponse;
import com.rsj.cloud.service.RackService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/racks")
@RequiredArgsConstructor
public class RackController {

    private final RackService rackService;

    @PostMapping
    @Loggable
    public RackResponse createRack(@RequestBody @Valid RackRequest request) {
        return rackService.createRack(request);
    }

    @GetMapping("/{id}")
    public RackResponse getRack(@PathVariable Long id) {
        return rackService.getRack(id);
    }

    @GetMapping
    public List<RackResponse> getAllRacks() {
        return rackService.getAllRacks();
    }

    @PutMapping("/{id}")
    public RackResponse updateRack(@PathVariable Long id, @RequestBody @Valid RackRequest request) {
        return rackService.updateRack(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteRack(@PathVariable Long id) {
        rackService.deleteRack(id);
    }
}

package com.rsj.cloud.controller;

import com.rsj.cloud.dto.inventory.ServerRequest;
import com.rsj.cloud.dto.inventory.ServerResponse;
import com.rsj.cloud.factory.InventoryFactory;
import com.rsj.cloud.inventory.ContainerFactory;
import com.rsj.cloud.inventory.PhysicalServerFactory;
import com.rsj.cloud.inventory.VirtualServerFactory;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/servers")
@RequiredArgsConstructor
public class ServerController {

    private final ApplicationContext context;

    @PostMapping
    public ServerResponse create(@RequestBody @Valid ServerRequest request) {
        return getInventoryFactory(request.type()).getServerService().createServer(request);
    }

    @GetMapping("/{type}/{id}")
    public ServerResponse get(@PathVariable Long id, @PathVariable String type) {
        return getInventoryFactory(type).getServerService().getServer(id);
    }

    @GetMapping("{type}/rack/{rackId}")
    public List<ServerResponse> getByRack(@PathVariable String type, @PathVariable Long rackId) {
        return getInventoryFactory(type).getServerService().getServersByRack(rackId);
    }

    @GetMapping("/{type}")
    public List<ServerResponse> getServersByType(@PathVariable String type) {
        return getInventoryFactory(type).getServerService().getServers();
    }

    @DeleteMapping("/{type}/{id}")
    public void delete(@PathVariable String type, @PathVariable Long id) {
        getInventoryFactory(type).getServerService().deleteServer(id);
    }

    public InventoryFactory getInventoryFactory(String type) {
        return switch (type) {
            case "ps" -> context.getBean(PhysicalServerFactory.class);
            case "vm" -> context.getBean(VirtualServerFactory.class);
            case "rack" -> context.getBean(ContainerFactory.class);
            default -> context.getBean(PhysicalServerFactory.class);
        };
    }
}
package com.rsj.cloud.inventory;

import com.rsj.cloud.factory.InventoryFactory;
import com.rsj.cloud.service.ServerService;
import com.rsj.cloud.service.impl.ServerServiceImpl;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class PhysicalServerFactory implements InventoryFactory {

    private final ServerServiceImpl serverService;

    @Override
    public ServerValidator getServerValidator() {
        return new DefaultServerValidator();
    }

    @Override
    public ServerService getServerService() {
        return serverService;
    }
}

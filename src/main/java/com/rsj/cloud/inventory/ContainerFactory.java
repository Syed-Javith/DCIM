package com.rsj.cloud.inventory;

import com.rsj.cloud.factory.InventoryFactory;
import com.rsj.cloud.service.ServerService;
import com.rsj.cloud.service.impl.ContainerService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ContainerFactory implements InventoryFactory {

    private final ContainerService containerService;

    @Override
    public ServerValidator getServerValidator() {
        return new ContainerValidator();
    }

    @Override
    public ServerService getServerService() {
        return containerService;
    }
}

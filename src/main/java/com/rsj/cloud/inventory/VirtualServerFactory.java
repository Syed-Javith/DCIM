package com.rsj.cloud.inventory;

import com.rsj.cloud.factory.InventoryFactory;
import com.rsj.cloud.service.ServerService;
import com.rsj.cloud.service.impl.VMService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class VirtualServerFactory implements InventoryFactory {

    private final VMService vmService;

    @Override
    public ServerValidator getServerValidator() {
        return new VirtualServerValidator();
    }

    @Override
    public ServerService getServerService() {
        return vmService;
    }
}

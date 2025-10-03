package com.rsj.cloud.factory;

import com.rsj.cloud.inventory.ServerValidator;
import com.rsj.cloud.service.ServerService;

public interface InventoryFactory {
    ServerValidator getServerValidator();
    ServerService getServerService();
}
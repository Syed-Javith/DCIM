package com.rsj.cloud.inventory;

import com.rsj.cloud.model.inventory.Server;

public class ContainerValidator implements ServerValidator{
    @Override
    public boolean validate(Server server) throws Exception {
        return false;
    }
}

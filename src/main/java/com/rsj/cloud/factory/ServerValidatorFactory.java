package com.rsj.cloud.factory;

import com.rsj.cloud.inventory.ContainerValidator;
import com.rsj.cloud.inventory.DefaultServerValidator;
import com.rsj.cloud.inventory.ServerValidator;
import com.rsj.cloud.inventory.VirtualServerValidator;
import com.rsj.cloud.util.InvUtil;

public class ServerValidatorFactory {

    ServerValidator getServerValidator(InvUtil.SERVER_TYPE type) {
        return switch (type) {
            case VM -> new VirtualServerValidator();
            case CONTAINER -> new ContainerValidator();
            default -> new DefaultServerValidator();
        };
    }
}
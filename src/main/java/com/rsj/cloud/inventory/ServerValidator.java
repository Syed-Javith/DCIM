package com.rsj.cloud.inventory;

import com.rsj.cloud.model.inventory.Server;

public interface ServerValidator {
    boolean validate(Server server) throws Exception;
}

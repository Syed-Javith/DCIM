package com.rsj.cloud.service;

import com.rsj.cloud.dto.RackRequest;
import com.rsj.cloud.dto.RackResponse;

import java.util.List;

public interface RackService {
    RackResponse createRack(RackRequest request);
    RackResponse getRack(Long id);
    List<RackResponse> getAllRacks();
    RackResponse updateRack(Long id, RackRequest request);
    void deleteRack(Long id);
}
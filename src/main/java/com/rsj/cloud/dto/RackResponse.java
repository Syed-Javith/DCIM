package com.rsj.cloud.dto;

public record RackResponse(
        Long id,
        String name,
        String location,
        int capacity
) {}


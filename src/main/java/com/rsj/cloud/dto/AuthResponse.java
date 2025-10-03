package com.rsj.cloud.dto;

import com.rsj.cloud.model.uac.Role;

import java.util.Set;

public record AuthResponse(String token, Set<Role> roles) {}
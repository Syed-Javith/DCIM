package com.rsj.cloud.service.impl;

import com.rsj.cloud.model.uac.RefreshToken;
import com.rsj.cloud.model.uac.User;
import com.rsj.cloud.repository.RefreshTokeRepository;
import com.rsj.cloud.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    @Value("${refresh-token.expiry}")
    private Long refreshTokenExpirationInSeconds;
    public final RefreshTokeRepository refreshTokeRepository;
    public final UserRepository userRepository;

    public RefreshToken createToken(String username) {
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setToken(UUID.randomUUID().toString());
        refreshToken.setExpiration(Instant.now().plusSeconds(refreshTokenExpirationInSeconds));
        refreshToken.setUser(userRepository.findByUsername(username));
        return refreshTokeRepository.save(refreshToken);
    }

    public void removeRefreshToken(User user) {
        refreshTokeRepository.deleteByUser(user);
    }
}

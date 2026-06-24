package com.example.base_spring_boot.models.services.impl;

import com.example.base_spring_boot.models.entities.RefreshToken;
import com.example.base_spring_boot.models.entities.User;
import com.example.base_spring_boot.models.repositories.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final UserRepository userRepository;

    private final Long refreshTokenDurationMs =
            7 * 24 * 60 * 60 * 1000L;

    public RefreshToken createRefreshToken(Long userId){

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        RefreshToken refreshToken = RefreshToken.builder()
                .user(user)
                .token(UUID.randomUUID().toString())
                .expiryDate(
                        Instant.now()
                                .plusMillis(refreshTokenDurationMs)
                )
                .revoked(false)
                .build();

        return refreshTokenRepository.save(refreshToken);
    }

    public RefreshToken verifyExpiration(RefreshToken token){

        if(token.getExpiryDate().compareTo(Instant.now()) < 0){

            refreshTokenRepository.delete(token);

            throw new RuntimeException(
                    "Refresh token was expired"
            );
        }

        if(token.isRevoked()){
            throw new RuntimeException(
                    "Refresh token revoked"
            );
        }

        return token;
    }
}

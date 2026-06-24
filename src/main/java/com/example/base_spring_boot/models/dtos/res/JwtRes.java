package com.example.base_spring_boot.models.dtos.res;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JwtRes {
    private String fullName;

    private String accessToken;

    private String refreshToken;

    private String role;
}

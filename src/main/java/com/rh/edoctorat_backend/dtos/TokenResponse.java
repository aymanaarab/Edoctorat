package com.rh.edoctorat_backend.dtos;

import lombok.Data;

@Data
public class TokenResponse {
    private String access;
    private String refresh;
}
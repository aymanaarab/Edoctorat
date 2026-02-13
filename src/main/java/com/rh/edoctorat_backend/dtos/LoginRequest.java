package com.rh.edoctorat_backend.dtos;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}
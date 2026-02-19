package com.rlsf.dto;

import com.rlsf.entity.User;
import lombok.Data;

@Data
public class LoginResponse {
    private String token;
    private User user;
    private String message;
}

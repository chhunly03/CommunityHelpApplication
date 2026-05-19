package com.communityhelp.feature.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank
    private String fullname;

    @NotBlank
    private String phone;

    @NotBlank
    private String password;

    private String province;

    private String email;
}
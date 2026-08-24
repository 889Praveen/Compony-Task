package com.efive.formmaster.formmaster.dto;

import lombok.Data;

@Data
public class ChangePasswordDTO {
    private Integer userId;
    private String currentPassword;
    private String newPassword;
}
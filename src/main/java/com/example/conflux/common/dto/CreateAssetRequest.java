package com.example.conflux.common.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateAssetRequest(
        @NotBlank(message = "name cannot be blank")
        String name,
        @NotBlank(message = "code cannot be blank")
        String code
) {
}

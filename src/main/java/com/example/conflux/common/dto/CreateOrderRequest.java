package com.example.conflux.common.dto;

import com.example.conflux.common.enums.OrderTypes;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record CreateOrderRequest(
        @NotBlank(message = "code of asset cannot be empty,null,blank")
        String code,
        @NotNull(message = "order type cannot be NULL")
        OrderTypes type,
        @Positive(message = "units need to be positive")
        int units,
        @NotNull(message = "price needs to be positive")
        @Positive(message = "price needs to be positive")
        BigDecimal price
) {
}

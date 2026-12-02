package com.r2s.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public final class FlashSaleDtos {
    private FlashSaleDtos() {}

    public record FlashCheckoutRequest(
            @NotNull @Positive Long productId,
            @NotNull @Min(1) Integer quantity
    ) {}
}

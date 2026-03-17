package it.schwarz.jobs.review.coupon.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ApplyCouponRequestDto(

        @Valid
        @NotNull
        BasketDto basket,
        
        // validation could be better or instead you can use @Min/@Max or BigDecimal to validate the value.
        // Also we can take a look if there is any better way of handling this value.
        @NotBlank
        @Size(min = 1, max = 20)
        String couponCode
) {
}

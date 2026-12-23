package com.example.GlobalExceptionHandler.payload;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class BidListingRequest {
    @NotBlank
    private String productName;
    private double reservePrice;
}

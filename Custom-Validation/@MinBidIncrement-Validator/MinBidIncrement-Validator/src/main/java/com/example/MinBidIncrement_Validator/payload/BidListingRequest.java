package com.example.MinBidIncrement_Validator.payload;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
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

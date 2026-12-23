package com.example.MinBidIncrement_Validator.payload;

import com.example.MinBidIncrement_Validator.customAnnotation.MinBidIncrement;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@MinBidIncrement
public class BidRequest {
    @NotNull
    private Long listingId;
    @NotNull
    private Long bidderId;
    @Positive
    private double amount;
    @NotNull(message = "No remarks provided")
    private String remarks;
}
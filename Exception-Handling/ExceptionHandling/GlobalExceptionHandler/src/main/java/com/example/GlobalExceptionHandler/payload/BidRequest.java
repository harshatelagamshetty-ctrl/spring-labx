package com.example.GlobalExceptionHandler.payload;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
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
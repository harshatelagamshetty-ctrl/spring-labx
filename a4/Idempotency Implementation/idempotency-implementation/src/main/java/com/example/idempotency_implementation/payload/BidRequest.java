package com.example.idempotency_implementation.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class BidRequest {
    Long productId;
    Long bidderId;
    BigDecimal bidAmount;
    String remarks;
}

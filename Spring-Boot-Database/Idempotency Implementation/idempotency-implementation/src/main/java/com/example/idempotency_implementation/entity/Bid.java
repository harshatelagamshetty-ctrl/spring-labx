package com.example.idempotency_implementation.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Bid {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long productId;

    private Long bidderId;

    private BigDecimal bidAmount;

    private String remarks;

    @Column(unique = true, nullable = false)
    private String idempotencyKey;
}

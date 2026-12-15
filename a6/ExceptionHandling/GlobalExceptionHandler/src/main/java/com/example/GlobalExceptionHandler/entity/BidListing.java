package com.example.GlobalExceptionHandler.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class BidListing {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String productName;
    private double reservePrice;
    private Double currentHighestBid;
    @Enumerated(EnumType.STRING)
    private AuctionStatus status=AuctionStatus.OPEN;
}

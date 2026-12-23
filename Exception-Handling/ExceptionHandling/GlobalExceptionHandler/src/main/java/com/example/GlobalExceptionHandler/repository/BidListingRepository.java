package com.example.GlobalExceptionHandler.repository;

import com.example.GlobalExceptionHandler.entity.Bid;
import com.example.GlobalExceptionHandler.entity.BidListing;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BidListingRepository extends JpaRepository<BidListing, Long> {

    Optional<BidListing> findByProductName(String productName);
}

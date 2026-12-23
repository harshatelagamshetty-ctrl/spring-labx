package com.example.MinBidIncrement_Validator.repository;

import com.example.MinBidIncrement_Validator.entity.BidListing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface BidListingRepository extends JpaRepository<BidListing,Long> {

    Optional<BidListing> findByProductName(String productName);
}

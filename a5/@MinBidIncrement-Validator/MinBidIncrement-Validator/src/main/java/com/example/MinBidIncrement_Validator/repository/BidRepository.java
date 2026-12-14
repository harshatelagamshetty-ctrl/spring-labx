package com.example.MinBidIncrement_Validator.repository;

import com.example.MinBidIncrement_Validator.entity.Bid;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BidRepository extends JpaRepository<Bid,Long> {

}

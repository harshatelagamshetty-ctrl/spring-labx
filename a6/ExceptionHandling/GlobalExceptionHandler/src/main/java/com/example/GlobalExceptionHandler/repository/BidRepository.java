package com.example.GlobalExceptionHandler.repository;

import com.example.GlobalExceptionHandler.entity.Bid;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BidRepository extends JpaRepository<Bid, Long> {
}

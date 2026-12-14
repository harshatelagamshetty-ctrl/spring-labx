package com.example.idempotency_implementation.repository;

import com.example.idempotency_implementation.entity.Bid;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BidRepository extends JpaRepository<Bid, Long> {
    Optional<Bid> findByIdempotencyKey(String idempotencyKey);
}
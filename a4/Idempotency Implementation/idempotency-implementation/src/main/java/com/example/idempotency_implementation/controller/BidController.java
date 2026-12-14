package com.example.idempotency_implementation.controller;


import com.example.idempotency_implementation.entity.Bid;
import com.example.idempotency_implementation.payload.BidRequest;
import com.example.idempotency_implementation.service.BidService;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
@Data

public class BidController {
    @Autowired
    private final BidService bidService;
    @PostMapping("/bid")
    public Bid createBid(@RequestBody BidRequest bidRequest, @RequestHeader("Idempotency-Key") String idempotencyKey) {
        return bidService.createBid(bidRequest,idempotencyKey);
    }
}
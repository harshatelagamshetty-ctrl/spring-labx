package com.example.MinBidIncrement_Validator.controller;

import com.example.MinBidIncrement_Validator.entity.Bid;
import com.example.MinBidIncrement_Validator.payload.BidRequest;
import com.example.MinBidIncrement_Validator.service.BidService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
@Data
public class BidController {
    @Autowired
    private BidService bidService;
    @PostMapping("/bid")
    public Bid bid(@Valid @RequestBody BidRequest bidRequest) {
        return bidService.placeBid(bidRequest);
    }
}

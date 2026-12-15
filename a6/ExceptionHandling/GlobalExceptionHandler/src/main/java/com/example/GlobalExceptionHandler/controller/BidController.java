package com.example.GlobalExceptionHandler.controller;

import com.example.GlobalExceptionHandler.entity.Bid;
import com.example.GlobalExceptionHandler.payload.BidRequest;
import com.example.GlobalExceptionHandler.service.BidService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@Data
@RequestMapping("/api")
public class BidController {
    @Autowired
    private final BidService bidService;

    @PostMapping("/bid")
    public ResponseEntity<Bid> placeBid(@Valid @RequestBody BidRequest bidRequest) {
        return bidService.placeBid(bidRequest);
    }
}

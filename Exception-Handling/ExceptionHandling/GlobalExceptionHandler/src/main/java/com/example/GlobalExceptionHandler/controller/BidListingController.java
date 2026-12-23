package com.example.GlobalExceptionHandler.controller;

import com.example.GlobalExceptionHandler.entity.BidListing;
import com.example.GlobalExceptionHandler.payload.BidListingRequest;
import com.example.GlobalExceptionHandler.payload.BidRequest;
import com.example.GlobalExceptionHandler.service.BidListingService;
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
public class BidListingController {
    @Autowired
    private final BidListingService bidListingService;
    @PostMapping("/bidlisting")
    public ResponseEntity<BidListing> bidListing(@Valid @RequestBody BidListingRequest bidListingRequest) {
        return bidListingService.registerListing(bidListingRequest);
    }
}

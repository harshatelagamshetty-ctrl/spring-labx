package com.example.MinBidIncrement_Validator.controller;

import com.example.MinBidIncrement_Validator.entity.BidListing;
import com.example.MinBidIncrement_Validator.payload.BidListingRequest;
import com.example.MinBidIncrement_Validator.service.BidListingService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
@Data
public class BidListingController {
    @Autowired
    private final BidListingService bidListingService;
    @PostMapping("/bidlisting")
    public BidListing enrollListing(@Valid @RequestBody BidListingRequest bidListingRequest){
        return bidListingService.enrollListing(bidListingRequest);
    }
}

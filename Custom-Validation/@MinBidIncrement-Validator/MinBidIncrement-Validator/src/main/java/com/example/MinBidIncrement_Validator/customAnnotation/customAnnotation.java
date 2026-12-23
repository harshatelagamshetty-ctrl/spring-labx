package com.example.MinBidIncrement_Validator.customAnnotation;

import com.example.MinBidIncrement_Validator.entity.BidListing;
import com.example.MinBidIncrement_Validator.payload.BidRequest;
import com.example.MinBidIncrement_Validator.repository.BidListingRepository;
import com.example.MinBidIncrement_Validator.repository.BidRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.AllArgsConstructor;
import lombok.Data;

import org.springframework.beans.factory.annotation.Autowired;

@AllArgsConstructor
@Data
public class customAnnotation implements ConstraintValidator<MinBidIncrement, BidRequest> {

    @Autowired
    private final BidListingRepository  bidListingRepository;

    @Autowired
    private final BidRepository bidRepository;

    @Override
    public boolean isValid(BidRequest bidRequest, ConstraintValidatorContext context) {
        BidListing listing = bidListingRepository
                .findById(bidRequest.getListingId())
                .orElse(null);
        if(listing == null) return false;
        double current;
        if(listing.getCurrentHighestBid()==null) current=listing.getReservePrice();
        else current=listing.getCurrentHighestBid();
        return bidRequest.getAmount()-current>=50;
    }
}

package com.example.MinBidIncrement_Validator.service;

import com.example.MinBidIncrement_Validator.entity.BidListing;
import com.example.MinBidIncrement_Validator.payload.BidListingRequest;
import com.example.MinBidIncrement_Validator.repository.BidListingRepository;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BidListingService{
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private BidListingRepository bidListingRepository;


    public BidListing enrollListing(@Valid BidListingRequest bidListingRequest) {

        BidListing bidListing = modelMapper.map(bidListingRequest, BidListing.class);
        // Check whether listing already exists or not
        Optional<BidListing> listing =
                bidListingRepository.findByProductName(bidListing.getProductName());
        if (listing.isPresent()) {
            throw new RuntimeException("Listing already exists");
        }
        bidListing.setCurrentHighestBid(null);
        return bidListingRepository.save(bidListing);
    }
}

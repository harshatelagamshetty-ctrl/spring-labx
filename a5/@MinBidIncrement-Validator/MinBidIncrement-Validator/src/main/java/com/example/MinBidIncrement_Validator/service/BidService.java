package com.example.MinBidIncrement_Validator.service;

import com.example.MinBidIncrement_Validator.entity.Bid;
import com.example.MinBidIncrement_Validator.entity.BidListing;
import com.example.MinBidIncrement_Validator.payload.BidRequest;
import com.example.MinBidIncrement_Validator.repository.BidListingRepository;
import com.example.MinBidIncrement_Validator.repository.BidRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
@Data
public class BidService {
    @Autowired
    private final BidRepository bidRepository;
    @Autowired
    private final BidListingRepository bidListingRepository;
    @Autowired
    private final ModelMapper modelMapper;

    public Bid placeBid(BidRequest request) {
        // 1. Fetch listing
        BidListing listing = bidListingRepository
                .findById(request.getListingId())
                .orElseThrow(() ->
                        new RuntimeException("Listing not found"));
        // 4. Convert DTO to Entity
        Bid bid = modelMapper.map(request, Bid.class);
        // 5. Save bid
        Bid savedBid = bidRepository.save(bid);
        // 6. Update the highest bid
        listing.setCurrentHighestBid(request.getAmount());
        bidListingRepository.save(listing);
        // 7. Return saved bid
        return savedBid;
    }
}

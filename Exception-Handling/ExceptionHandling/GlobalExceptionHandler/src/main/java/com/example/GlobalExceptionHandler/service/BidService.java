package com.example.GlobalExceptionHandler.service;

import com.example.GlobalExceptionHandler.entity.AuctionStatus;
import com.example.GlobalExceptionHandler.entity.Bid;
import com.example.GlobalExceptionHandler.entity.BidListing;
import com.example.GlobalExceptionHandler.exceptions.AuctionClosedException;
import com.example.GlobalExceptionHandler.exceptions.ResourceNotFoundException;
import com.example.GlobalExceptionHandler.payload.BidRequest;
import com.example.GlobalExceptionHandler.repository.BidListingRepository;
import com.example.GlobalExceptionHandler.repository.BidRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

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

    public ResponseEntity<Bid> placeBid(BidRequest request) {

        // 1. Fetch listing
        BidListing listing = bidListingRepository
                .findById(request.getListingId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                request.getListingId(), "Bid Listing"));
        if(listing.getStatus().equals(AuctionStatus.CLOSED)) throw new AuctionClosedException("Auction Closed!!");

        // 2. Validate minimum bid increment
        double current;

        if (listing.getCurrentHighestBid() == null) {
            current = listing.getReservePrice();
        } else {
            current = listing.getCurrentHighestBid();
        }

        if (request.getAmount() - current < 50) {
            throw new IllegalArgumentException(
                    "Bid must be at least 50 more than the current highest bid");
        }

        // 3. Convert DTO to Entity
        Bid bid = modelMapper.map(request, Bid.class);

        // 4. Save bid
        Bid savedBid = bidRepository.save(bid);

        // 5. Update the highest bid
        listing.setCurrentHighestBid(request.getAmount());
        bidListingRepository.save(listing);

        // 6. Return saved bid
        return ResponseEntity.ok(savedBid);
    }
}

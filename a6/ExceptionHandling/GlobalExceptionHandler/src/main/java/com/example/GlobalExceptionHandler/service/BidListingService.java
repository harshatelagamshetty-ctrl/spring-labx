package com.example.GlobalExceptionHandler.service;

import com.example.GlobalExceptionHandler.entity.BidListing;
import com.example.GlobalExceptionHandler.exceptions.DuplicateResource;
import com.example.GlobalExceptionHandler.payload.BidListingRequest;
import com.example.GlobalExceptionHandler.repository.BidListingRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
@Data
public class BidListingService {

    @Autowired
    private final BidListingRepository bidListingRepository;
    @Autowired
    private final ModelMapper modelMapper;

    public ResponseEntity<BidListing> registerListing(@Valid BidListingRequest bidListingRequest) {
        BidListing bidListing = modelMapper.map(bidListingRequest, BidListing.class);
        // Check whether listing already exists or not
        Optional<BidListing> listing =
                bidListingRepository.findByProductName(bidListing.getProductName());
        if (listing.isPresent()) {
            throw new DuplicateResource("Listing already exists");
        }
        bidListing.setCurrentHighestBid(null);
        bidListingRepository.save(bidListing);
        return  ResponseEntity.ok(bidListing);
    }
}

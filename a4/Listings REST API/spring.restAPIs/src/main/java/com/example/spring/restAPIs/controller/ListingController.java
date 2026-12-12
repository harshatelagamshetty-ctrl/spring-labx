package com.example.spring.restAPIs.controller;

import com.example.spring.restAPIs.dto.request.ListingRequest;
import com.example.spring.restAPIs.dto.response.ListingResponse;
import com.example.spring.restAPIs.service.ListingService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@Data
@RequestMapping("/rest/api")
public class ListingController {

    @Autowired
    private final ListingService listingService;

    @GetMapping("/listings/{id}")
    public ResponseEntity<ListingResponse> get(@PathVariable Long id){
        return listingService.getListing(id);
    }

    @PostMapping("/listings")
    public ResponseEntity<ListingResponse> createListing(@Valid @RequestBody ListingRequest listingRequest){
        return listingService.createBidListing(listingRequest);
    }

    @GetMapping("/listings")
    public ResponseEntity<List<ListingRequest>> getListings(){
        return listingService.getAllListings();
    }
}
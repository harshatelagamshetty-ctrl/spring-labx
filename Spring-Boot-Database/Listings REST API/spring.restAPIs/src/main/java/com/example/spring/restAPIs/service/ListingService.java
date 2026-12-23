package com.example.spring.restAPIs.service;

import com.example.spring.restAPIs.dto.request.ListingRequest;
import com.example.spring.restAPIs.dto.response.ListingResponse;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ListingService {

    public static List<ListingRequest> list=new ArrayList<ListingRequest>();

    @Autowired
    public ModelMapper modelMapper;

    public ResponseEntity<ListingResponse> getListing(Long id) {
        boolean flag=false;
        for (ListingRequest lr : list) {
            if (lr.cropLotId.equals(id)) {
                flag=true;
                ListingResponse listingResponse= modelMapper.map(lr, ListingResponse.class);
                return ResponseEntity.ok(listingResponse);
            }
        }
        throw new RuntimeException("Listing not found");
    }
    public ResponseEntity<ListingResponse> createBidListing(ListingRequest listingRequest) {
        if(listingRequest.getCropLotId()==null) throw new RuntimeException("CropLotId is null");
        list.add(listingRequest);
        ListingResponse listingResponse= modelMapper.map(listingRequest, ListingResponse.class);
        return ResponseEntity.ok(listingResponse);
    }

    public ResponseEntity<List<ListingRequest>> getAllListings() {
        if(list.isEmpty()) throw new RuntimeException("Listing is empty");
        return ResponseEntity.ok(list);
    }
}
package com.example.idempotency_implementation.service;

import com.example.idempotency_implementation.entity.Bid;
import com.example.idempotency_implementation.payload.BidRequest;
import com.example.idempotency_implementation.repository.BidRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BidService {
    @Autowired
    private BidRepository bidRepository;

    @Autowired
    private ModelMapper modelMapper;

    public Bid createBid(BidRequest bidRequest, String idempotencyKey) {
        Optional<Bid> bid=bidRepository.findByIdempotencyKey(idempotencyKey);
        if(bid.isPresent()) {
            return bid.get();
        }
        Bid newBid=modelMapper.map(bidRequest,Bid.class);
        newBid.setIdempotencyKey(idempotencyKey);
        bidRepository.save(newBid);
        return newBid;
    }
}
package com.example.demo.service.impl;

import com.example.demo.dto.CreditDecisionDto;
import com.example.demo.dto.CreditRequestDto;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.kafka.CreditEventProducer;
import com.example.demo.model.CreditRequest;
import com.example.demo.repository.CreditRequestRepository;
import com.example.demo.service.CreditRequestService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CreditRequestServiceImpl implements CreditRequestService {

    private final CreditRequestRepository repository;
    private final CreditEventProducer creditEventProducer;

    public CreditRequestServiceImpl(
            CreditRequestRepository repository,
            CreditEventProducer creditEventProducer
    ) {
        this.repository = repository;
        this.creditEventProducer = creditEventProducer;
    }

    @Override
    public CreditRequest createRequest(CreditRequestDto dto, String rmId) {

        CreditRequest request = new CreditRequest();
        request.setClientId(dto.getClientId());
        request.setSubmittedBy(rmId);
        request.setRequestAmount(dto.getRequestAmount());
        request.setTenureMonths(dto.getTenureMonths());
        request.setPurpose(dto.getPurpose());
        request.setStatus("PENDING");
        request.setRemarks("");

        // 1. Save to DB
        CreditRequest savedRequest = repository.save(request);

        // 2. Publish Kafka event
        creditEventProducer.publishCreditCreated(savedRequest.getId());

        return savedRequest;
    }

    @Override
    public List<CreditRequest> getRequestsForRM(String rmId) {
        return repository.findBySubmittedBy(rmId);
    }

    @Override
    public List<CreditRequest> getAllRequests() {
        return repository.findAll();
    }

    @Override
    public CreditRequest updateStatus(String id, CreditDecisionDto dto) {

        CreditRequest request = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Credit request not found"));

        request.setStatus(dto.getStatus());
        request.setRemarks(dto.getRemarks());

        CreditRequest updatedRequest = repository.save(request);

        // Optional: publish decision event
        creditEventProducer.publishCreditCreated(updatedRequest.getId());

        return updatedRequest;
    }
}




//package com.example.demo.service.impl;
//
//import com.example.demo.dto.CreditDecisionDto;
//
//import com.example.demo.dto.CreditRequestDto;
//import com.example.demo.exception.ResourceNotFoundException;
//
//import com.example.demo.model.CreditRequest;
//import com.example.demo.repository.CreditRequestRepository;
//import com.example.demo.service.CreditRequestService;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Service
//public class CreditRequestServiceImpl implements CreditRequestService {
//
//    private final CreditRequestRepository repository;
//
//    public CreditRequestServiceImpl(CreditRequestRepository repository) {
//        this.repository = repository;
//    }
//
//    @Override
//    public CreditRequest createRequest(CreditRequestDto dto, String rmId) {
//
//        CreditRequest request = new CreditRequest();
//        request.setClientId(dto.getClientId());
//        request.setSubmittedBy(rmId);
//        request.setRequestAmount(dto.getRequestAmount());
//        request.setTenureMonths(dto.getTenureMonths());
//        request.setPurpose(dto.getPurpose());
//        request.setStatus("PENDING");
//        request.setRemarks("");
//        
//
//        return repository.save(request);
//    }
//
//    @Override
//    public List<CreditRequest> getRequestsForRM(String rmId) {
//        return repository.findBySubmittedBy(rmId);
//    }
//
//    @Override
//    public List<CreditRequest> getAllRequests() {
//        return repository.findAll();
//    }
//
//    @Override
//    public CreditRequest updateStatus(String id, CreditDecisionDto dto) {
//
//        CreditRequest request = repository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Credit request not found"));
//
//        request.setStatus(dto.getStatus());
//        request.setRemarks(dto.getRemarks());
//
//        return repository.save(request);
//    }
//    
//   
//}

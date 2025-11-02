package com.example.demo.service;

import com.example.demo.entity.ApplicationRequest;
import com.example.demo.entity.Operator;
import com.example.demo.repository.ApplicationRequestRepository;
import com.example.demo.repository.OperatorRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OperatorService {
    private final OperatorRepository operatorRepo;
    private final ApplicationRequestRepository requestRepo;
    public OperatorService(OperatorRepository operatorRepo, ApplicationRequestRepository requestRepo) {
        this.operatorRepo = operatorRepo;
        this.requestRepo = requestRepo;
    }
    public List<Operator> findAll() { return operatorRepo.findAll(); }
    public Operator create(Operator op) { return operatorRepo.save(op); }
    public ApplicationRequest assignToRequest(Long operatorId, Long requestId) {
        Operator op = operatorRepo.findById(operatorId).orElseThrow(() -> new RuntimeException("Operator not found: " + operatorId));
        ApplicationRequest req = requestRepo.findById(requestId).orElseThrow(() -> new RuntimeException("Request not found: " + requestId));
        req.setOperatorId(op.getId());
        return requestRepo.save(req);
    }
}

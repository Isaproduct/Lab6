package com.example.demo.service;

import com.example.demo.entity.ApplicationRequest;
import com.example.demo.repository.ApplicationRequestRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ApplicationRequestService {
    private final ApplicationRequestRepository repo;
    public ApplicationRequestService(ApplicationRequestRepository repo) { this.repo = repo; }
    public List<ApplicationRequest> findAll() { return repo.findAll(); }
    public ApplicationRequest findById(Long id) { return repo.findById(id).orElseThrow(() -> new RuntimeException("Request not found: " + id)); }
    public ApplicationRequest create(ApplicationRequest req) { return repo.save(req); }
    public ApplicationRequest update(Long id, ApplicationRequest patch) {
        ApplicationRequest r = findById(id);
        if (patch.getUserName() != null) r.setUserName(patch.getUserName());
        if (patch.getCourseId() != null) r.setCourseId(patch.getCourseId());
        if (patch.getCommentary() != null) r.setCommentary(patch.getCommentary());
        if (patch.getPhone() != null) r.setPhone(patch.getPhone());
        r.setHandled(patch.isHandled());
        if (patch.getOperatorId() != null) r.setOperatorId(patch.getOperatorId());
        return repo.save(r);
    }
    public void delete(Long id) { repo.deleteById(id); }
}

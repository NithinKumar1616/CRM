package com.trasng.featurerequests.service;
import com.trasng.featurerequests.entity.FeatureRequest;
import com.trasng.featurerequests.repository.FeatureRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class FeatureRequestService {
    @Autowired
    private FeatureRequestRepository repository;
    public List<FeatureRequest> getAllRequests() {
        return repository.findAll();
    }
    public FeatureRequest createRequest(FeatureRequest request) {
        return repository.save(request);
    }
    public FeatureRequest vote(Long id) {
        FeatureRequest req = repository.findById(id).orElseThrow();
        req.setUpvotes(req.getUpvotes() + 1);
        return repository.save(req);
    }
    public void seedRequests(List<FeatureRequest> requests) {
        if (!repository.findAll().isEmpty()) return;
        repository.saveAll(requests);
    }
}





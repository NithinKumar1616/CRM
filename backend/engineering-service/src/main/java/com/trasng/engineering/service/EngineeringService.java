package com.trasng.engineering.service;
import com.trasng.engineering.entity.PullRequest;
import com.trasng.engineering.repository.PullRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Service
public class EngineeringService {
    @Autowired
    private PullRequestRepository prRepository;
    public Map<String, Object> getPRMetrics() {
        List<PullRequest> allPRs = prRepository.findAll();
        long openPRs = allPRs.stream().filter(pr -> "OPEN".equals(pr.getStatus())).count();
        long failingBuilds = 1; // Hardcoded as per requirements
        int sprintReadiness = 78; // Hardcoded as per requirements
        Map<String, Object> metrics = new HashMap<>();
        metrics.put("openPRs", (int) openPRs);
        metrics.put("failingBuilds", (int) failingBuilds);
        metrics.put("sprintReadiness", sprintReadiness);
        return metrics;
    }
    public List<PullRequest> getAllPRs() {
        return prRepository.findAll();
    }
    public void seedPRs(List<PullRequest> prs) {
        if (!prRepository.findAll().isEmpty()) return;
        prRepository.saveAll(prs);
    }
}





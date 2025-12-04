package com.trasng.featureusage.service;
import com.trasng.featureusage.entity.FeatureUsage;
import com.trasng.featureusage.repository.FeatureUsageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Service
public class FeatureUsageService {
    @Autowired
    private FeatureUsageRepository repository;
    public List<FeatureUsage> getTopFeatures() {
        return repository.findTop10ByOrderByUsageCountDesc();
    }
    public Map<String, Object> getSummary() {
        List<FeatureUsage> all = repository.findAll();
        int total = all.stream().mapToInt(FeatureUsage::getUsageCount).sum();
        Map<String, Object> summary = new HashMap<>();
        summary.put("totalUsage", total);
        summary.put("featureCount", all.size());
        return summary;
    }
    public void seedUsage(List<FeatureUsage> usage) {
        if (!repository.findAll().isEmpty()) return;
        repository.saveAll(usage);
    }
}





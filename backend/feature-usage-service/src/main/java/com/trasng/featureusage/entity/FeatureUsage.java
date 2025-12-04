package com.trasng.featureusage.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "feature_usage")
public class FeatureUsage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String featureName;
    private Integer usageCount;
    private LocalDateTime createdAt = LocalDateTime.now();
    public FeatureUsage() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFeatureName() { return featureName; }
    public void setFeatureName(String featureName) { this.featureName = featureName; }
    public Integer getUsageCount() { return usageCount; }
    public void setUsageCount(Integer usageCount) { this.usageCount = usageCount; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}





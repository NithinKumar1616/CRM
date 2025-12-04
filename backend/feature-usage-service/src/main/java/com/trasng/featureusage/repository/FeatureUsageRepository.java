package com.trasng.featureusage.repository;
import com.trasng.featureusage.entity.FeatureUsage;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface FeatureUsageRepository extends JpaRepository<FeatureUsage, Long> {
    List<FeatureUsage> findTop10ByOrderByUsageCountDesc();
}





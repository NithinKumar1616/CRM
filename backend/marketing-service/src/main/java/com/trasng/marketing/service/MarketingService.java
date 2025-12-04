package com.trasng.marketing.service;
import com.trasng.marketing.entity.ABTest;
import com.trasng.marketing.entity.Campaign;
import com.trasng.marketing.repository.ABTestRepository;
import com.trasng.marketing.repository.CampaignRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class MarketingService {
    @Autowired
    private CampaignRepository campaignRepository;
    @Autowired
    private ABTestRepository abTestRepository;
    public List<Campaign> getAllCampaigns() {
        return campaignRepository.findAll();
    }
    public List<ABTest> getAllABTests() {
        return abTestRepository.findAll();
    }
    public void seedData(List<Campaign> campaigns, List<ABTest> abTests) {
        if (!campaignRepository.findAll().isEmpty()) return;
        campaignRepository.saveAll(campaigns);
        abTestRepository.saveAll(abTests);
    }
}





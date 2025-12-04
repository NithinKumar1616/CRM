package com.trasng.sales.service;
import com.trasng.sales.entity.Deal;
import com.trasng.sales.repository.DealRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class SalesService {
    @Autowired
    private DealRepository dealRepository;
    public List<Deal> getAllDeals() {
        return dealRepository.findAll();
    }
    public List<Deal> getPipeline() {
        return dealRepository.findAll();
    }
    public void seedDeals(List<Deal> deals) {
        if (!dealRepository.findAll().isEmpty()) return;
        dealRepository.saveAll(deals);
    }
}





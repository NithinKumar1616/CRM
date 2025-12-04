package com.trasng.feedback.service;
import com.trasng.feedback.entity.Feedback;
import com.trasng.feedback.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class FeedbackService {
    @Autowired
    private FeedbackRepository repository;
    public List<Feedback> getAllFeedback() {
        return repository.findAll();
    }
    public Feedback createFeedback(Feedback feedback) {
        return repository.save(feedback);
    }
    public void seedFeedback(List<Feedback> feedback) {
        if (!repository.findAll().isEmpty()) return;
        repository.saveAll(feedback);
    }
}





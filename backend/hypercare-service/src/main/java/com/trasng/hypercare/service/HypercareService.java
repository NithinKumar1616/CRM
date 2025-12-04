package com.trasng.hypercare.service;
import com.trasng.hypercare.entity.Session;
import com.trasng.hypercare.repository.SessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class HypercareService {
    @Autowired
    private SessionRepository sessionRepository;
    public List<Session> getAllSessions() {
        return sessionRepository.findAll();
    }
    public void seedSessions(List<Session> sessions) {
        if (!sessionRepository.findAll().isEmpty()) return;
        sessionRepository.saveAll(sessions);
    }
}





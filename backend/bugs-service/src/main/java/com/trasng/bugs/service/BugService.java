package com.trasng.bugs.service;
import com.trasng.bugs.entity.Bug;
import com.trasng.bugs.repository.BugRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class BugService {
    @Autowired
    private BugRepository repository;
    public List<Bug> getAllBugs() {
        return repository.findAll();
    }
    public Bug createBug(Bug bug) {
        return repository.save(bug);
    }
    public Bug updateBug(Long id, Bug bug) {
        Bug existing = repository.findById(id).orElseThrow();
        if (bug.getStatus() != null) existing.setStatus(bug.getStatus());
        if (bug.getTitle() != null) existing.setTitle(bug.getTitle());
        return repository.save(existing);
    }
    public void seedBugs(List<Bug> bugs) {
        if (!repository.findAll().isEmpty()) return;
        repository.saveAll(bugs);
    }
}





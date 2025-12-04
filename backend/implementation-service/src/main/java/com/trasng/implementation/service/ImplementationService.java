package com.trasng.implementation.service;
import com.trasng.implementation.entity.Project;
import com.trasng.implementation.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ImplementationService {
    @Autowired
    private ProjectRepository projectRepository;
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }
    public void seedProjects(List<Project> projects) {
        if (!projectRepository.findAll().isEmpty()) return;
        projectRepository.saveAll(projects);
    }
}





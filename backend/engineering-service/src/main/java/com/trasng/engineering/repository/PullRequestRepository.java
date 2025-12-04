package com.trasng.engineering.repository;
import com.trasng.engineering.entity.PullRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PullRequestRepository extends JpaRepository<PullRequest, Long> {
    List<PullRequest> findByStatus(String status);
}





package com.trasng.bugs.repository;
import com.trasng.bugs.entity.Bug;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BugRepository extends JpaRepository<Bug, Long> {}





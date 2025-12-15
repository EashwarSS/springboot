package com.spring.spring_jpa.repo;

import com.spring.spring_jpa.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepo extends JpaRepository<JobPost, Integer> {
}

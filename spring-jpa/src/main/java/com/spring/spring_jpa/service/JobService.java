package com.spring.spring_jpa.service;

import com.spring.spring_jpa.model.JobPost;
import com.spring.spring_jpa.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    public JobRepo repo;

    //method to return all JobPosts
    public List<JobPost> getAllJobs() {
        return repo.findAll();

    }

    public JobPost getJob(int postId) {
    }

    public void addJob(JobPost jobPost) {
    }

    public void updateJob(JobPost jobPost) {
    }

    public void deleteJob(int postId) {
    }

    public void load() {
    }

    public List<JobPost> search(String keyword) {
        return repo.findByPostProfileContainingOrPostDescContaining(keyword)
    }
}

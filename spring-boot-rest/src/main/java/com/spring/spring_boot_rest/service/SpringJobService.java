package com.spring.spring_boot_rest.service;

import com.spring.spring_boot_rest.model.SpringJobPost;
import com.spring.spring_boot_rest.repo.SpringJobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.*;
import java.util.List;

@Service
public class SpringJobService {
        @Autowired
        public SpringJobRepo springJobRepo;

    public List<SpringJobPost> getAllJobs() {
        return springJobRepo.getAllJobs();

    }
    // method to add a jobPost
    public void addJob(SpringJobPost springjobPost) {
        springJobRepo.addJob(springjobPost);

    }

    public SpringJobPost getJob(int postId) {
        return  springJobRepo.getJob(postId);
    }

    public void updateJob(SpringJobPost springjobPost) {
        springJobRepo.updateJob(springjobPost);

    }

    public void deleteJob(int postId) {
        springJobRepo.deleteJob(postId);

    }

}

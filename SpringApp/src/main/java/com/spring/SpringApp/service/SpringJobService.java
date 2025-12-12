package com.spring.SpringApp.service;

import com.spring.SpringApp.model.SpringJobPost;
import com.spring.SpringApp.repo.SpringJobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.*;
import java.util.List;

@Service
public class SpringJobService {
        @Autowired
        public SpringJobRepo repo;


        // method to add a jobPost
        public void addJob(SpringJobPost springJobPost) {
            repo.addJob(springJobPost);

        }


        //method to return all JobPosts
        public List<SpringJobPost> getAllJobs() {
            return repo.getAllJobs();


        }

    }

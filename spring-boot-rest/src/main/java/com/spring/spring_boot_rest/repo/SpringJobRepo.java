package com.spring.spring_boot_rest.repo;

import com.spring.spring_boot_rest.model.SpringJobPost;
import org.springframework.stereotype.Repository;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class SpringJobRepo {

        // ArrayList to store JobPost objects
        List<SpringJobPost> jobs = new ArrayList<>(Arrays.asList(

                new SpringJobPost(1, "Java Developer", "Must have good experience in core Java and advanced Java", 2,
                        List.of("Core Java", "J2EE", "Spring Boot", "Hibernate")),


                new SpringJobPost(2, "Frontend Developer", "Experience in building responsive web applications using React", 3,
                        List.of("HTML", "CSS", "JavaScript", "React")),


                new SpringJobPost(3, "Data Scientist", "Strong background in machine learning and data analysis", 4,
                        List.of("Python", "Machine Learning", "Data Analysis")),


                new SpringJobPost(4, "Network Engineer", "Design and implement computer networks for efficient data communication", 5,
                        List.of("Networking", "Cisco", "Routing", "Switching")),


                new SpringJobPost(5, "Mobile App Developer", "Experience in mobile app development for iOS and Android", 3,
                        List.of("iOS Development", "Android Development", "Mobile App"))
        ));

        // method to return all JobPosts
        public List<SpringJobPost> getAllJobs() {
            return jobs;
        }

        // method to save a job post object into arrayList
        public void addJob(SpringJobPost job) {
            jobs.add(job);
            System.out.println(jobs);

        }


    public SpringJobPost getJob(int postId) {
            for(SpringJobPost job : jobs) {
                if (job.getPostId() == postId) {
                    return job;
                }
            }
        return null;
    }

    public void updateJob(SpringJobPost springjobPost) {
        for (SpringJobPost jobPost1 : jobs) {
            if (jobPost1.getPostId() == springjobPost.getPostId()) {

                jobPost1.setPostProfile(springjobPost.getPostProfile());
                jobPost1.setPostDesc(springjobPost.getPostDesc());
                jobPost1.setReqExperience(springjobPost.getReqExperience());
                springjobPost.setPostTechStack(springjobPost.getPostTechStack());

            }
        }
    }
    public void deleteJob(int postId) {
        for(SpringJobPost springjobPost : jobs) {
            if (springjobPost.getPostId() == postId) {
                jobs.remove(springjobPost);
            }
        }
    }
}

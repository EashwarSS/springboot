package com.spring.spring_boot_rest.controller;

import com.spring.spring_boot_rest.model.SpringJobPost;
import com.spring.spring_boot_rest.service.SpringJobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
//@Controller
@RestController
//@CrossOrigin(origins = "http://localhost:3000") // This is for react applications
public class SpringJobRestController {

        @Autowired
        private SpringJobService springJobService;

            @GetMapping("springjobPosts")
//            @GetMapping(path="springjobPosts", produces ={"application/json"})
//            @ResponseBody
            public List<SpringJobPost> getAllJobs() {
                return springJobService.getAllJobs();
            }

            @GetMapping("/springjobPost/{postId}")
            public SpringJobPost getJob(@PathVariable("postId") int postId) {
                return springJobService.getJob(postId);
            }

    @PostMapping("springjobPost")
//    @PostMapping(path="springjobPosts", consumes ={"application/xml"})
    public SpringJobPost addJob(@RequestBody SpringJobPost jobPost) {
        springJobService.addJob(jobPost);
        return springJobService.getJob(jobPost.getPostId());
    }

    @PutMapping("springjobPost")
    public SpringJobPost updateJob(@RequestBody SpringJobPost springjobPost) {
        springJobService.updateJob(springjobPost);
        return springJobService.getJob(springjobPost.getPostId());
    }

    @DeleteMapping("springjobPost/{postId}")
    public String deleteJob(@PathVariable int postId)
    {
        springJobService.deleteJob(postId);
        return "Deleted";
    }
}

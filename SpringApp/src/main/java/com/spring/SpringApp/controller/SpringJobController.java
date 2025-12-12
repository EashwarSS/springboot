package com.spring.SpringApp.controller;

import com.spring.SpringApp.model.SpringJobPost;
import com.spring.SpringApp.service.SpringJobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import javax.swing.*;
import java.util.List;

@Controller
public class SpringJobController {

    @Autowired
    private SpringJobService service;


    @GetMapping({"/", "home"})
    public String home() {
        return "home";
    }


    @GetMapping("addjob")
    public String addJob() {
        return "addjob";
    }


//    @PostMapping("handleForm")
//    public String handleForm(SpringJobPost springjobPost) {
//        service.addJob(springjobPost);
//        return "success";
//
//    }

    @PostMapping("handleForm")
    public String handleForm(SpringJobPost springjobPost, Model model) {

        service.addJob(springjobPost);

        // send the job object to success.jsp
        model.addAttribute("jobPost", springjobPost);

        return "success";
    }


    @GetMapping("viewalljobs")
    public String viewJobs(Model m) {
        List<SpringJobPost> jobs = service.getAllJobs();
        m.addAttribute("springjobPosts", jobs);

        return "viewalljobs";
    }

}
package com.spring.SpringBootWeb;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {

    @RequestMapping("/home")
    public String home() {
//        return "index.jsp";
        return "index"; //model object
    }

    @ModelAttribute("course")
    public String courseName() {
        return "Java";
    }

//    Below code works, trying in different ways
//      WAY 1
//    @RequestMapping("add")
//    public String add(HttpSession session, HttpServletRequest req) {
//        int num1=Integer.parseInt(req.getParameter("num1"));
//        int num2=Integer.parseInt(req.getParameter("num2"));
//        int result=num1+num2;
//        session.setAttribute("result", result);
//
//        return "result.jsp";

//        WAY 2
//        @RequestMapping("add")
//        public String add(@RequestParam("num1") int num1, @RequestParam("num2") int num2, HttpSession session) {
////        int result = num1 + num2;
//        int result = num1 + num2 + 1;
//        session.setAttribute("result", result);
//        return "result.jsp";

//          WAY 3
//          @RequestMapping("add")
//          public String add(@RequestParam("num1") int num1, @RequestParam("num2") int num2, Model model) {
//              int result = num1 + num2;
//              model.addAttribute("result", result);
//              return "result.jsp";

//    WAY 4 : model object.. for this adding prefix, suffix in application.properties file
//          @RequestMapping("add")
//          public String add(@RequestParam("num1") int num1, @RequestParam("num2") int num2, Model model) {
//              int result = num1 + num2;
//              model.addAttribute("result", result);
//              return "result";

    //          WAY 5: Model and view
          @RequestMapping("add")
          public ModelAndView add(@RequestParam("num1") int num1, @RequestParam("num2") int num2, ModelAndView mv) {
              int result = num1 + num2;
              mv.addObject("result", result);
              mv.setViewName("result");
              return mv;
          }

          @RequestMapping("addAlien")
//          public String addAlien(@ModelAttribute("alien") Alien alien) {
          public String addAlien(Alien alien) {
//              Alien alien = new Alien();
//              alien.setAid(aid);
//              alien.setName(name);

//              mv.addObject("alien", alien);
//              mv.setViewName("result");
              return "result";
      }
}

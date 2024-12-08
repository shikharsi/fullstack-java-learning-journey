package com.shikhar.ServletExSpringBoot;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import Model.Alien;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;


@Controller
public class HomeController {

    @ModelAttribute("course")
    public String courseName(){
        return "Java";
    }

    @RequestMapping("/")
    public String home(){
        System.out.println("In Home");
        // return("index.jsp");
        // return("index");    //update in properties file
        return ("alien");
    }


    // Servlet way of doing
    // @RequestMapping("add")
    // public String add(HttpServletRequest req, HttpSession session){
    //     System.out.println("In add");
    //     int n1=Integer.parseInt(req.getParameter("num1"));
    //     int n2=Integer.parseInt(req.getParameter("num2"));
    //     var result=n1+n2;
    //     session.setAttribute("result", result);
    //     return ("result.jsp");
    // }

    // Servlet way of doing with session
    // @RequestMapping("add")
    // public String add(@RequestParam("num1") int num,int num2, HttpSession session){
    //     System.out.println("In add");
    //     var result=num+num2;
    //     session.setAttribute("result", result);
    //     return ("result.jsp");
    // }

    // Servlet way of doing with Model
    // @RequestMapping("add")
    // public String add(@RequestParam("num1") int num,int num2, Model model){
    //     System.out.println("In add");
    //     var result=num+num2;
    //     model.addAttribute("result", result);
    //     // return ("result.jsp");
    //     return ("result");   //update in properties file
    // }    

    // Servlet way of doing with Model
    @RequestMapping("add")
    public ModelAndView add(@RequestParam("num1") int num,int num2, ModelAndView mv){
        System.out.println("In add");
        var result=num+num2;
        mv.addObject("result", result);
        mv.setViewName("result");
        return mv;
    }

    // @RequestMapping("addAlien")
    // public ModelAndView addAlien(@RequestParam("aid") int id,String aname, ModelAndView mv){
    //     Alien alien =new Alien();
    //     alien.setAid(id);
    //     alien.setAname(aname);
    //     mv.addObject("alien", alien);
    //     mv.setViewName("result");
    //     return mv;
    // }

    //Model Attribute an dassign the value directly to alien and it's not compulsory to show it will add as auto and we can also use
    // @ModelAttribute("alien1") for change the name in jsp
    @RequestMapping("addAlien")
    public String addAlien(@ModelAttribute Alien alien){
        return ("result");
    }
}

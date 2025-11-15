package com.scm.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller 
public class PageController {

    @RequestMapping("/home")
    public String home(Model model){
        System.out.println("Home page is called");

        // sending data to view
        model.addAttribute("name", "Substring technologies");
        model.addAttribute("admin", "dev");
        return "home"; // it return a page name home
    }

    // About route
    @RequestMapping("/about")
    public String aboutPage(Model model){
        model.addAttribute("isLogin", true);
        System.out.println("about page called");
        return "about";
    }

    @RequestMapping("/services")
    public String servicesPage(){
        System.out.println("services page called");
        return "services";
    }


}

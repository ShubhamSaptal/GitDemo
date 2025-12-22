package com.app;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.app.model.Student;

@Controller
public class HomeController {

    @RequestMapping("/")
    public String preLogin() {
        return "login";
    }

    @RequestMapping("/log")
    public String loginStudent(@RequestParam("uname") String uname,
                               @RequestParam("pass") String pass) {
        System.out.println("Username: " + uname);
        System.out.println("Password: " + pass);
        return "success";
    }

    @RequestMapping("/register")
    public String preRegister() {
        return "register";
    }

    @RequestMapping("/reg")
    public String registerStudent(@ModelAttribute Student stu) {
        System.out.println(stu.getRollno());
        System.out.println(stu.getName());
        System.out.println(stu.getMarks());
        System.out.println(stu.getUname());
        System.out.println(stu.getPass());

        return "success";
    }
}


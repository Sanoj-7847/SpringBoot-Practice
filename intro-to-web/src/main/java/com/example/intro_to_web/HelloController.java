package com.example.intro_to_web;

import java.io.PrintWriter;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class HelloController {
    
    @RequestMapping("/hello")
    public void helloSpring(PrintWriter printWriter) {
        System.out.println("Hello Web");
        printWriter.println("Hello Web in Browser");
    }

    // @RequestMapping({"/", "/home"})
    // public void home(PrintWriter printWriter) {
    //     printWriter.println("Home Page");
    // }

    @RequestMapping({"/", "/home"})
    public String home() {
        return "home";
    }

    // @RequestMapping("/contact")
    // public void contactPage(PrintWriter printWriter) {
    //      printWriter.println("Contact Page");
    //      printWriter.println("Devtool works");
    // }

    @RequestMapping("/contact")
    public String contactPage(Model model) {
        model.addAttribute("name", "Sanoj Patri");
        model.addAttribute("phone", "7847080668");
        return "contact";
    }

    // @RequestMapping("/form")
    // public String form() {
    //     return "form";
    // }

    // @RequestMapping("/submit")
    // public String submitForm(@RequestParam(value = "Name" , defaultValue = "Rakesh", required = false) String studentName, @RequestParam(value = "Roll") int studentRoll) {
    //     System.out.println(studentName + "\t" + studentRoll);
    //     return "details";
    // }

    // @RequestMapping(value = "/submit", method = RequestMethod.POST)
    //     public String submitForm(@ModelAttribute Student student, Model model) {
    //     System.out.println(student.getName() + "\t" + student.getRoll());
    //     model.addAttribute("stud", student);
    //     return "details";
    // }

    @GetMapping(value = "/form")
    public String form() {
    return "form";
    }

    @PostMapping("/submit")
    public String submitForm(@ModelAttribute Student student, Model model) {
    model.addAttribute("stud", student);
    return "details";

    }

    @GetMapping("/multi-submit")
    public String showStudents(Model model) {
    Student student1 = new Student("Sanoj",50);
    Student student2 = new Student("Rakesh",45);
    Student student3 = new Student("Manoj",34);

    model.addAttribute("students", List.of(student1,student2,student3));
    return "details";
    }
}
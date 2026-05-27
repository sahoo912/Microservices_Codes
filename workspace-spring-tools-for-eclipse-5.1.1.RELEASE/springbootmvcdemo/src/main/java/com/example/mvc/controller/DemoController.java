package com.example.mvc.controller;

import java.util.ArrayList;
import java.util.List;
 
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
 
import com.example.mvc.model.Student;
 
@Controller
public class DemoController {
 
	@PostMapping("/validate")
	public String validate(@RequestParam("lid") String username, @RequestParam("pwd") String passwd) {
		if (username.equals("admin") && passwd.equals("12345"))
			return "success";
		else
			return "fail";
	}
 
	@GetMapping("/show")
	public String show(Model model) {
		List<Student> students = new ArrayList();
		students.add(new Student(1, "Kumar", "CSE"));
		students.add(new Student(2, "Anil", "EEE"));
		students.add(new Student(3, "Suresh", "ECE"));
		students.add(new Student(4, "John", "CSE"));
		students.add(new Student(5, "Manoj", "Civil"));
		model.addAttribute("data", students);
		return "show";
	}
 
	@GetMapping("/home")
	public String home(Model model) {
		model.addAttribute("name", "Kuamr");
		model.addAttribute("city", "Chennai");
		return "home";
	}
 
	@GetMapping("/login")
	public ModelAndView getHome() {
		return new ModelAndView("login");
	}
 
	@GetMapping("/logout")
	public String logout() {
		return "logout";
	}
}
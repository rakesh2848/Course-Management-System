package com.groupbuyhub.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties.Apiversion.Use;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.groupbuyhub.entity.Course;
import com.groupbuyhub.entity.User;
import com.groupbuyhub.repository.UserRepository;
import com.groupbuyhub.service.CourseService;
import com.groupbuyhub.service.UserService;
import org.springframework.ui.Model;

@Controller

public class AuthController {
	 @Autowired

	    private UserService userService;
	 
	 @Autowired
	 private CourseService courseService;
	 
	 @Autowired
	 private UserRepository userRepository;

	    public AuthController(UserService userService) {
	        this.userService = userService;
	    }

	    @GetMapping("/register")
	    public String registerPage(Model model) {
	        model.addAttribute("user", new User());
	        return "register";
	    }

	    @PostMapping("/register")
	    public String registerUser(@ModelAttribute User user) {
	        userService.registerUser(user);
	        return "redirect:/login";
	    }

	    @GetMapping("/login")
	    public String loginPage(Model model) {
	    	model.addAttribute("user",new Use());
	        return "login";
	    }

	    @GetMapping("/home")
	    public String homePage() {
	        return "home";
	    }
	    @GetMapping("/products")
	    public String productsPage() {
	        return "products";
	    }
	    @GetMapping("/profile")
	    public String profilePage(Model model, Principal principle)
	    {
	    	String email=principle.getName();
	    	
	    	User user=userRepository.findByEmail(email)
	    			.orElse(null);
	    	
	    	model.addAttribute("user",user);
	    	return "profile";
	    }
	   
	    @GetMapping("/assignments")
	    public String assignmentsPages()
	    {
	    	return "assignments";
	    }
	    @GetMapping("/attendance")
	    public String attendance()
	    {
	    	return "attendance";
	    }
	    @GetMapping("/exams")
	    public String examPage()
	    {
	    	return "exams";
	    }
	    @GetMapping("/results")
	    public String resultsPage()
	    {
	    	return "results";
	    }
	    @GetMapping("/announcements")
	    public String announcementsPage() {
	        return "announcements";
	    }
	    @GetMapping("/courses")
	    public String coursesPages(Model model)
	    {
	    	model.addAttribute("courses",courseService.getAllCourse());
	    	return "courses";
	    }
	    @GetMapping("/editCourse/{id}")
	    public String editCourse(@PathVariable Long id, Model model)
	    {
	        Course course = courseService.getCourseById(id);

	        model.addAttribute("course", course);

	        return "edit-course";
	    }
	    @GetMapping("/search")
	    public String searchCourse(@RequestParam String keyword
	    		,Model model)
	    {
	    	
	    	List<Course> courses=courseService.searchCourse(keyword);
	    	model.addAttribute("courses",courses);
	    	return "courses";
	    }
	   
	}
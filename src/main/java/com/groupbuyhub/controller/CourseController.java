package com.groupbuyhub.controller;

import java.util.List;
import org.springframework.ui.Model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.groupbuyhub.entity.Course;
import com.groupbuyhub.service.CourseService;


@Controller
@RequestMapping("/api/courses")
public class CourseController {
	
	@Autowired
	private CourseService courseService;
	
	@PostMapping
	public Course addCourse(@RequestBody Course course)
	{
		return courseService.addCourse(course);
	}
	
	@GetMapping
	public List<Course> getAllCourse()
	{
		return courseService.getAllCourse();
	}
	
	@PostMapping("/saveCourse")
	public String saveCourse(Course course)
	{
		courseService.addCourse(course);
		return "redirect:/courses";
		
		
	}
	 @GetMapping("/deleteCourse/{id}")
	    public String deleteCourse(@PathVariable Long id) {

	        courseService.deleteCourse(id);

	        return "redirect:/courses";
	    }
	 @GetMapping("/editCourse/{id}")
	 public String editCourse(@PathVariable Long id,Model model)
	 {
		 Course course=courseService.getCourseById(id);
		 
		 model.addAttribute("course",course);
		 
		 return "edit-course";
		 
	 }
	 @PostMapping("/updateCourse")
	 public String updateCourse(Course course)
	 {
	     courseService.addCourse(course);

	     return "redirect:/courses";
	 }

	
}

package com.groupbuyhub.service;

import java.util.List;

import com.groupbuyhub.entity.Course;

public interface  CourseService {
	
	Course addCourse(Course course);
	
	List<Course> getAllCourse();
	void deleteCourse(Long id);
	 Course getCourseById(Long id);
	 List<Course> searchCourse(String keyword);

}

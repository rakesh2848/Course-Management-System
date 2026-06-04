package com.groupbuyhub.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.groupbuyhub.entity.Course;
import com.groupbuyhub.repository.CourseRepository;
@Service
public class CourseImplService implements CourseService {
	
	@Autowired
	
	private CourseRepository courseRepository;
	
	@Override
	public Course addCourse(Course course)
	{
		return courseRepository.save(course);
	}
	
	@Override
	public List<Course> getAllCourse()
	{
		return courseRepository.findAll();
	}
	@Override
    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }
	@Override
	public Course getCourseById(Long id) {
	    return courseRepository.findById(id).orElse(null);
	}
	@Override
	public List<Course> searchCourse(String keyword) {
	    return courseRepository
	            .findByCourseNameContainingIgnoreCase(keyword);
	}

}

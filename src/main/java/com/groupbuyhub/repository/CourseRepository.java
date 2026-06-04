package com.groupbuyhub.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.groupbuyhub.entity.Course;

public  interface CourseRepository extends JpaRepository<Course,Long> {
	
List<Course>  findByCourseNameContainingIgnoreCase(String keyword);
}

package com.riya.service;

import java.util.List;

import com.riya.model.Course;

public interface ICourseService {
	
	String addCourse(Course c);
	Course viewCourseById(int courseId);
	List<Course> viewAllCourses();
	String updateCourse(int id,Course updateCourse);
	String deleteCourse(int id);

}

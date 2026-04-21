package com.riya.service;

import java.util.ArrayList;
import java.util.List;

import com.riya.model.Course;

public class CourseServiceImpl implements ICourseService{
	
	ArrayList<Course> al = new ArrayList<Course>();

	@Override
	public String addCourse(Course c) {
		al.add(c);
		return "Course added successfuly";
	}

	@Override
	public Course viewCourseById(int courseId) {
		for(Course c : al) {
			if(c.getCourseId()==courseId)
				return c;
		}
		return null;
	}

	//view all
	@Override
	public List<Course> viewAllCourses() {
		return al;
	}

	//update
	@Override
	public String updateCourse(int id, Course updateCourse) {
		for(Course c : al) {
			if(c.getCourseId()==id) {
				c.setCourseName(updateCourse.getCourseName());
				c.setCourseDuration(updateCourse.getCourseDuration());
				c.setCourseFee(updateCourse.getCourseFee());
				return "Course updated successfully";
			}
		}
		return "Course not found";
	}

	//delete
	@Override
	public String deleteCourse(int id) {
		for(Course c : al) {
			if(c.getCourseId()==id) {
				al.remove(c);
				return "Course deleted successfully";
			}
		}
		return "Course not found";
	}

}

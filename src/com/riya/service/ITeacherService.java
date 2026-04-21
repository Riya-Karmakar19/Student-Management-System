package com.riya.service;

import java.util.List;

import com.riya.model.Teacher;

public interface ITeacherService {
	
	String addTeacher(Teacher tech);
	Teacher viewTeacherById(int id);
	List<Teacher> viewAllTeacher();
	String updateTeacher(int id, Teacher updateTeacher);
	String deleteTeacher(int id);

}

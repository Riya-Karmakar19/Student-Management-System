package com.riya.service;

import java.util.List;

import com.riya.model.Student;

public interface IStudentService {
	
	String addStudent(Student stud);
	Student viewStudentById(int studId);
	List<Student> viewAllStudentList();
	String updateStudent(int studId,Student updateStudent);
	String deleteStudent(int studId);
	

}

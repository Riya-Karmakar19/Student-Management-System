package com.riya.service;

import java.util.ArrayList;
import java.util.List;

import com.riya.model.Student;

public class StudentServiceImpl implements IStudentService{
	
	ArrayList<Student> al = new ArrayList<Student>();

	//Add student
	@Override
	public String addStudent(Student stud) {
		al.add(stud);
		return "Student details added successfully";
	}

	//view student details
	@Override
	public Student viewStudentById(int studId) {
		
		for(Student stu : al) {
			if(stu.getStudentId()==studId)
				return stu;
		}
		return null;
	}

	//view all student details
	@Override
	public List<Student> viewAllStudentList() {
		return al;
	}

	//update student details
	@Override
	public String updateStudent(int studId, Student updateStudent) {

		for(Student stu : al) {
			if(stu.getStudentId()==studId) {
				stu.setStudentName(updateStudent.getStudentName());
				stu.setStudentAge(updateStudent.getStudentAge());
				stu.setStudentCourse(updateStudent.getStudentCourse());
				return "Student details updated successfully";
				
			}
		}
		return "Student not found";
	}

	//remove student details
	@Override
	public String deleteStudent(int studId) {
		for(Student stu : al) {
			if(stu.getStudentId()==studId) {
				al.remove(stu);
				return "Student details deleted successfully";
			}
		}
		return "Student not found";
	}

	
}

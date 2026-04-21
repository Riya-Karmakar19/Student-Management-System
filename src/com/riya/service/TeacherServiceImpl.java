package com.riya.service;

import java.util.ArrayList;
import java.util.List;

import com.riya.model.Teacher;

public class TeacherServiceImpl implements ITeacherService{
	
	ArrayList<Teacher> al = new ArrayList<Teacher>();

	@Override
	public String addTeacher(Teacher tech) {
		al.add(tech);
		return "Teacher details added successfully";
	}

	@Override
	public Teacher viewTeacherById(int id) {
		for(Teacher t: al) {
			if(t.getTeacherId()==id) {
				return t;
			}
		}
		return null;
	}

	@Override
	public List<Teacher> viewAllTeacher() {
		return al;
	}

	@Override
	public String updateTeacher(int id, Teacher updateTeacher) {
		for(Teacher t :al) {
			if(t.getTeacherId()==id) {
				t.setTeacherName(updateTeacher.getTeacherName());
				t.setTeacherSubject(updateTeacher.getTeacherSubject());
				t.setTeaherSalary(updateTeacher.getTeaherSalary());
				
				return "Teacher details updated successfully";
			}
		}
		return "Teacher details not found";
	}

	@Override
	public String deleteTeacher(int id) {
		for(Teacher t : al) {
			if(t.getTeacherId()==id) {
				al.remove(t);
				return "Teacher details deleted successfully";
			}
		}
		return "Teacher details not found";
	}

}

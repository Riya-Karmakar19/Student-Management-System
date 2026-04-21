package com.riya.model;

public class Teacher {
	
	private int teacherId;
	private String teacherName;
	private String teacherSubject;
	private double teaherSalary;
	
	public Teacher(int teacherId, String teacherName, String teacherSubject, double teaherSalary) {
		super();
		this.teacherId = teacherId;
		this.teacherName = teacherName;
		this.teacherSubject = teacherSubject;
		this.teaherSalary = teaherSalary;
	}

	public int getTeacherId() {
		return teacherId;
	}

	public void setTeacherId(int teacherId) {
		this.teacherId = teacherId;
	}

	public String getTeacherName() {
		return teacherName;
	}

	public void setTeacherName(String teacherName) {
		this.teacherName = teacherName;
	}

	public String getTeacherSubject() {
		return teacherSubject;
	}

	public void setTeacherSubject(String teacherSubject) {
		this.teacherSubject = teacherSubject;
	}

	public double getTeaherSalary() {
		return teaherSalary;
	}

	public void setTeaherSalary(double teaherSalary) {
		this.teaherSalary = teaherSalary;
	}

	@Override
	public String toString() {
		return "Teacher [teacherId=" + teacherId + ", teacherName=" + teacherName + ", teacherSubject=" + teacherSubject
				+ ", teaherSalary=" + teaherSalary + "]";
	}
	
	

}

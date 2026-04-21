package com.riya.model;

public class Student {
	
	private int studentId;
	private String studentName;
	private int StudentAge;
	private String studentCourse;
	
	public Student(int studentId, String studentName, int studentAge, String studentCourse) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		StudentAge = studentAge;
		this.studentCourse = studentCourse;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public int getStudentAge() {
		return StudentAge;
	}

	public void setStudentAge(int studentAge) {
		StudentAge = studentAge;
	}

	public String getStudentCourse() {
		return studentCourse;
	}

	public void setStudentCourse(String studentCourse) {
		this.studentCourse = studentCourse;
	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + ", StudentAge=" + StudentAge
				+ ", studentCourse=" + studentCourse + "]";
	}
}

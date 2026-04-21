package com.riya.controller;

import java.util.List;
import java.util.Scanner;

import com.riya.model.Student;
import com.riya.service.StudentServiceImpl;

public class StudentController {

	public static void main(String[] args) {
		
		StudentServiceImpl studentImplementation = new StudentServiceImpl();
		
		while(true) {
			Scanner sc = new Scanner(System.in);
			System.out.println("1. Add Student");
			System.out.println("2. View Student");
			System.out.println("3. View All Student");
			System.out.println("4. Update Student");
			System.out.println("5. Delete Student");
			
			System.out.println("Enter the operation from above that you want to perform");
			int choice = sc.nextInt();
			
			switch(choice) {
			
			case 1: 
				System.out.println("============Add Student Details==============");
				
				System.out.println("Enter Student Id: ");
				int sId = sc.nextInt();
				
				System.out.println("Enter Student Name: ");
				String sName = sc.next();
				
				System.out.println("Enter Student Age: ");
				int sAge = sc.nextInt();
				
				System.out.println("Enter Student Course: ");
				String sCourse = sc.next();
				
				Student stu = new Student(sId,sName,sAge,sCourse);
				String result = studentImplementation.addStudent(stu);
				System.out.println(result);
				
				break;
				
			case 2: 
				System.out.println("=============View Single Student Detail============== ");
				
				System.out.println("Enter the Student Id that you want to view: ");
				int stuId = sc.nextInt();
				
				Student viewStudent = studentImplementation.viewStudentById(stuId);
				System.out.println(viewStudent);
				
				break;
				
			case 3:
				System.out.println("=============View All Student Details=============");
				
				List<Student> viewAllStudent = studentImplementation.viewAllStudentList();
				
				for(Student s : viewAllStudent) {
					System.out.println(s);
				}
				
				break;
				
			case 4:
				System.out.println("============Update Student Detail============");
				
				System.out.println("Enter student id that you want to update: ");
				int studId = sc.nextInt();
				
				System.out.println("Enter updated student Name: ");
				String studName = sc.next();
				
				System.out.println("Enter updated student age: ");
				int studAge = sc.nextInt();
				
				System.out.println("Enter updated course1: ");
				String studCourse = sc.next();
				
				Student upStudent = new Student(studId, studName, studAge,studCourse);
				String updateStudent = studentImplementation.updateStudent(studId, upStudent);
				System.out.println(updateStudent);
				
				break;
				
			case 5: 
				System.out.println("==============Delete student detail===============");
				
				System.out.println("Enter Student id that you want to delete: ");
				int delId = sc.nextInt();
				
				String delStudent = studentImplementation.deleteStudent(delId);
				System.out.println(delStudent);
				break;
				
			default :
				System.out.println("Invalid choice");
				
						
			}
		}
		

	}

}

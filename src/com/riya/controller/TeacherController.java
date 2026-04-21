package com.riya.controller;

import java.util.List;
import java.util.Scanner;

import com.riya.model.Teacher;
import com.riya.service.TeacherServiceImpl;

public class TeacherController {
	
	public static void main(String[] args) {
		
		TeacherServiceImpl teacherImplementation = new TeacherServiceImpl();
		
		while(true) {
			Scanner sc = new Scanner(System.in);
			System.out.println("1. Add Teacher");
			System.out.println("2. View Teacher Details");
			System.out.println("3. View All Teacher Details");
			System.out.println("4. Update Teacher Details");
			System.out.println("5. Delete Teacher Details");
			
			System.out.println("Enter the operation from above that you want to perform");
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1 :
				System.out.println("=============Add Teacher details==============");
				
				System.out.println("Enter Teacher Id: ");
				int tId = sc.nextInt();
				
				System.out.println("Enter Teacher name: ");
				String tName = sc.next();
				
				System.out.println("Enter Teacher subject: ");
				String tSubject = sc.next();
				
				System.out.println("Enter Teacher Salary: ");
				double tSalary = sc.nextDouble();
				
				Teacher t = new Teacher(tId,tName,tSubject,tSalary);
				String result = teacherImplementation.addTeacher(t);
				System.out.println(result);
				break;
				
			case 2:
				System.out.println("============View Teacher Details============");
				
				System.out.println("Enter Teacher id: ");
				int teaId = sc.nextInt();
				
				Teacher viewTeacher = teacherImplementation.viewTeacherById(teaId);
				System.out.println(viewTeacher);
				break;
				
			case 3:
				System.out.println("============View All Teacher Details===========");
				
				List<Teacher> teacher = teacherImplementation.viewAllTeacher();
				
				for(Teacher t1 : teacher) {
					System.out.println(t1);
				}
				break;
				
			case 4:
				System.out.println("==============Update Teacher Details===============");
				System.out.println("Enter the teacher's id you want to update: ");
				int teacherId = sc.nextInt();
				
				System.out.println("Enter the updated Teacher name: ");
				String teacherName = sc.next();
				
				System.out.println("Enter the updated teacher subject: ");
				String teacherSubject = sc.next();
				
				System.out.println("Enter the updated teacher salary: ");
				double teacherSalary = sc.nextDouble();
				
				Teacher upTeacher = new Teacher(teacherId,teacherName,teacherSubject,teacherSalary);
				String updTeacher = teacherImplementation.updateTeacher(teacherId, upTeacher);
				System.out.println(updTeacher);
				break;
				
			case 5:
				System.out.println("=============Delete Teacher Details=============");
				System.out.println("Enter the teacher id to be deleted: ");
				int delId = sc.nextInt();
				
				String delTeacher = teacherImplementation.deleteTeacher(delId);
				System.out.println(delTeacher);
				break;
				
				default : 
					System.out.println("Invalid choice");
			}
			
		}
	}

}

package com.riya.controller;

import java.util.List;
import java.util.Scanner;

import com.riya.model.Course;
import com.riya.service.CourseServiceImpl;

public class CourseController {
	
	public static void main(String[] args) {
		
		CourseServiceImpl courseImplementation = new CourseServiceImpl();
		
		while(true) {
			Scanner sc = new Scanner(System.in);
			System.out.println("1. Add Course");
			System.out.println("2. View Course");
			System.out.println("3. View All Course");
			System.out.println("4. Update Course");
			System.out.println("5. Delete Course");
			
			System.out.println("Enter the operation from above that you want to perform");
			int choice = sc.nextInt();
			
			switch(choice) {
			
			case 1:
				System.out.println("===========Add Course===========");
				
				System.out.println("Enter course Id: ");
				int cId = sc.nextInt();
				
				System.out.println("Enter Course Name: ");
				String cName =sc.next();
				
				System.out.println("Enter Course Duration: " );
				int cDuration = sc.nextInt();
				
				System.out.println("Enter Course fee: ");
				double cFee = sc.nextDouble();
				
				Course course = new Course(cId,cName,cDuration,cFee);
				String result = courseImplementation.addCourse(course);
				System.out.println(result);
				break;
				
			case 2:
				System.out.println("============View Course============");
				System.out.println("Enter the id you want to view: ");
				int courseId = sc.nextInt();
				
				Course courseResult = courseImplementation.viewCourseById(courseId);
				System.out.println(courseResult);
				
				break;
				
			case 3:
				System.out.println("=============View All Course===============");
				
				List<Course> courseList = courseImplementation.viewAllCourses();
				
				for(Course c1 : courseList) {
					System.out.println(c1);
				}
				break;
				
			case 4:
				System.out.println("==============Update Course================");
				
				System.out.println("Enter the course id to be updated: ");
				int couId = sc.nextInt();
				
				System.out.println("Enter the updated Course name: ");
				String name = sc.next();
				
				System.out.println("Enter the updated course duration: ");
				int duration = sc.nextInt();
				
				System.out.println("Enter the updated course fees: ");
				double fee = sc.nextDouble();
				
				Course upCourse = new Course(couId,name,duration,fee);
				String updCourse = courseImplementation.updateCourse(couId, upCourse);
				System.out.println(updCourse);
				
				break;
				
			case 5:
				System.out.println("============Delete Course============");
				System.out.println("Enter the course id that has to be updated: ");
				int delId = sc.nextInt();
				
				String delCourse = courseImplementation.deleteCourse(delId);
				System.out.println(delCourse);
				
				break;
				
				default :
					System.out.println("Invalid Choice");
			}
		}
	}

}

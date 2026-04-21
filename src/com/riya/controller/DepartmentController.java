package com.riya.controller;

import java.util.List;
import java.util.Scanner;

import com.riya.model.Department;
import com.riya.service.DepartmentServiceImpl;

public class DepartmentController {
	
	public static void main(String[] args) {
		
		DepartmentServiceImpl departmentImplementation = new DepartmentServiceImpl();
		
		Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1. Add Department");
            System.out.println("2. View Department");
            System.out.println("3. View All Departments");
            System.out.println("4. Update Department");
            System.out.println("5. Delete Department");
            
            System.out.println("Enter the operation from above that you want to perform");
			int choice = sc.nextInt();
			
			switch(choice) {
			
			case 1: 
				System.out.println("===============Add Department===============");
				System.out.println("Enter dept id: ");
				int deptId = sc.nextInt();
				
				System.out.println("Enter dept name: ");
				String deptName = sc.next();
				
				System.out.println("Enter dept location: ");
				String deptLoc = sc.next();
				
				System.out.println("Enter total students: ");
				int deptTotal = sc.nextInt();
				
				Department department = new Department(deptId,deptName,deptLoc,deptTotal);
				String result = departmentImplementation.addDepartment(department);
				System.out.println(result);
				
				break;
				
			case 2:
				System.out.println("================View Department================");
				
				System.out.println("Enter the id you want to view: ");
				int viewId = sc.nextInt();
				
				Department viewResult = departmentImplementation.viewDeptById(viewId);
				System.out.println(viewResult);
				break;
				
			case 3:
				System.out.println("============View All Department=============");
				
				List<Department> deptList = departmentImplementation.viewAllDept();
				for(Department viewDept : deptList) {
					System.out.println(viewDept);
				}
				break;
				
			case 4:
				System.out.println("============Update Department==========");
				
				System.out.println("Enter Dept id: ");
                int upId = sc.nextInt();
				
				System.out.println("Enter dept name: ");
				String upName = sc.next();
				
				System.out.println("Enter dept location: ");
				String upLoc = sc.next();
				
				System.out.println("Enter total students: ");
				int upTotal = sc.nextInt();
				
				Department upDepartment = new Department(upId,upName,upLoc,upTotal);
				String upResult = departmentImplementation.updateDeptment(upId, upDepartment);
				System.out.println(upResult);
				
				break;
				
			case 5:
				System.out.println("==============Delete Department==============");
				
				System.out.println("Enter the dept id you want to delete: ");
				int delId = sc.nextInt();
				
				String delDepartment = departmentImplementation.deleteDepartment(delId);
				System.out.println(delDepartment);
				break;
				
				default:
					System.out.println("Invalid choice");
			}
			
        }
	}

}

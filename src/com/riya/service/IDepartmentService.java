package com.riya.service;

import java.util.List;

import com.riya.model.Department;

public interface IDepartmentService {
	
	String addDepartment(Department dept);
	Department viewDeptById(int deptId);
	List<Department> viewAllDept();
	String updateDeptment(int deptId , Department updateDept);
	String deleteDepartment(int deptId);

}

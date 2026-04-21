package com.riya.service;

import java.util.ArrayList;
import java.util.List;

import com.riya.model.Department;

public class DepartmentServiceImpl implements IDepartmentService{
	
	ArrayList<Department> al = new ArrayList<Department>();

	@Override
	public String addDepartment(Department dept) {
        al.add(dept);
        return "Department added successfully";
    }

	@Override
	public Department viewDeptById(int deptId) {
		for(Department d : al) {
			if(d.getDeptId() == deptId) {
				return d;
			}
		}
		return null;
	}

	@Override
	public List<Department> viewAllDept() {
		return al;
	}

	@Override
	public String updateDeptment(int deptId, Department updateDept) {
		for(Department d : al) {
			if(d.getDeptId()==deptId) {
				d.setDeptName(updateDept.getDeptName());
				d.setDeptLocation(updateDept.getDeptLocation());
				d.setTotalStudents(updateDept.getTotalStudents());
				return "Department updated successfully";
			}
		}
		return "Department not found";
	}

	@Override
	public String deleteDepartment(int deptId) {
		for(Department d : al) {
			if(d.getDeptId()==deptId) {
				al.remove(d);
				return "Department deleted successfully";
			}
		}
		return "Department not found";
	}
	
	

}

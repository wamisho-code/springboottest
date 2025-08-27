package com.wamisho.SpringTutorial.service;

import com.wamisho.SpringTutorial.entity.Department;
import com.wamisho.SpringTutorial.error.DepartmentNotFoundException;

import java.util.List;

public interface DepartmentService {
    public Department saveDepartment(Department department);

    public List<Department> fetchDepartment();

    Department fetchDepartmentById(Long departmentID) throws DepartmentNotFoundException;

    void deleteDepartmentById(Long departmentID);

    Department updateDepartment(Long departmentID, Department department);

    Department findDepartmentByName(String name);
}

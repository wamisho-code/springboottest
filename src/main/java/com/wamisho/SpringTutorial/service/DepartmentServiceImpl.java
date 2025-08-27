package com.wamisho.SpringTutorial.service;

import com.wamisho.SpringTutorial.entity.Department;
import com.wamisho.SpringTutorial.error.DepartmentNotFoundException;
import com.wamisho.SpringTutorial.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;
    @Override
    public Department saveDepartment(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    public List<Department> fetchDepartment() {
        return departmentRepository.findAll();
    }

    @Override
    public Department fetchDepartmentById(Long departmentID) throws DepartmentNotFoundException {
        Optional<Department> department= departmentRepository.findById(departmentID);
        if(!department.isPresent()){
            throw new DepartmentNotFoundException("Department Not Available");
        }
        return department.get();
    }

    @Override
    public void deleteDepartmentById(Long departmentID) {
        departmentRepository.deleteById(departmentID);
    }

    @Override
    public Department updateDepartment(Long departmentID, Department department) {
        Department department1= departmentRepository.findById(departmentID).get();
        if (Objects.nonNull(department1.getDepartmentName())
                && !"".equalsIgnoreCase(department1.getDepartmentName())
        ) {
            department1.setDepartmentName(department.getDepartmentName());
        }
        if (Objects.nonNull(department1.getDepartmentCode())
                && !"".equalsIgnoreCase(department1.getDepartmentCode())
        ) {
            department1.setDepartmentCode(department.getDepartmentCode());
        }
        if (Objects.nonNull(department1.getDepartmentAddress())
                && !"".equalsIgnoreCase(department1.getDepartmentAddress())
        ) {
            department1.setDepartmentAddress(department.getDepartmentAddress());
        }
        return departmentRepository.save(department1);
    }

    @Override
    public Department findDepartmentByName(String name) {
            return  departmentRepository.findByDepartmentNameIgnoreCase(name);
    }
}

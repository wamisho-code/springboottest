package com.wamisho.SpringTutorial.controller;

import com.wamisho.SpringTutorial.entity.Department;
import com.wamisho.SpringTutorial.error.DepartmentNotFoundException;
import com.wamisho.SpringTutorial.service.DepartmentService;
import com.wamisho.SpringTutorial.service.DepartmentServiceImpl;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
public class DepartmentController {
    @Autowired
    private  DepartmentService departmentService;
    private  final Logger LOGGER= LoggerFactory.getLogger(DepartmentController.class);
    @PostMapping("/departments")
    public Department saveDepartment(@Valid @RequestBody Department department){
            return  departmentService.saveDepartment(department);
    }
    @GetMapping("/departments")
    public List<Department> fetchDepartmentList(){
        LOGGER.info("inside fetchDepartmentList ");
            return departmentService.fetchDepartment();
    }
    @GetMapping("/departmenter/{id}")
    public ResponseEntity<?> fetchDepartmentById(@PathVariable("id") Long departmentID) {
        try {
            Department dept = departmentService.fetchDepartmentById(departmentID);
            return ResponseEntity.ok(dept); // 200 OK
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Collections.singletonMap("message", e.getMessage())); // 404 Not Found
        }
    }

    @GetMapping("/delete-department/{id}")
    public String deleteDepartmentByID(@PathVariable("id") Long departmentID){
        departmentService.deleteDepartmentById(departmentID);
        return "Department deleted Successfully!!!";

    }
    @PutMapping("/update-department/{id}")
    public Department updateDepartment(@PathVariable("id") Long departmentID,@RequestBody Department department){
        return  departmentService.updateDepartment(departmentID,department);
    }
    @GetMapping("/department/name/{name}")
    public Department fetchDepartmentByName(@PathVariable("name") String name){
        return  departmentService.findDepartmentByName(name);
    }

}

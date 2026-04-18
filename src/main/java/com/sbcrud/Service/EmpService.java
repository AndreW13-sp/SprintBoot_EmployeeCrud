package com.sbcrud.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.sbcrud.Model.Employee;
import com.sbcrud.Repository.EmpRepository;

@Service
public class EmpService {

    @Autowired
    EmpRepository repo;

    // Get All Employees
    public ResponseEntity<List<Employee>> getAllEmpList() {
        List<Employee> list = repo.getEmployeeList();
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(list);
    }

    // Get Employee by ID
    public ResponseEntity<Employee> getEmpById(int id) {
        Employee emp = repo.getEmpById(id);
        if (emp == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(emp);
    }

    // Add Employee
    public ResponseEntity<List<Employee>> addNewEmp(Employee emp) {
        List<Employee> list = repo.newEmp(emp);
        return ResponseEntity.status(HttpStatus.CREATED).body(list);
    }

    // Update Employee
    public ResponseEntity<List<Employee>> updEmpById(int id, Employee emp) {
        List<Employee> list = repo.updEmp(id, emp);
        if (list == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(list);
    }

    // Delete Employee
    public ResponseEntity<String> delEmpById(int id) {
        boolean result = repo.delEmp(id);
        if (result) {
            return ResponseEntity.ok("Deleted Successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Employee not found");
        }
    }
}
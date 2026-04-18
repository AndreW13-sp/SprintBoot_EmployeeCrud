package com.sbcrud.Controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import com.sbcrud.Model.Employee;
import com.sbcrud.Service.EmpService;

@RestController
@RequestMapping("/api")
public class EmpController {

    @Autowired
    EmpService eServ;

    @GetMapping("/employees")
    public ResponseEntity<List<Employee>> getAllEmpList() {
        return eServ.getAllEmpList();
    }

    @GetMapping("/emp/{id}")
    public ResponseEntity<Employee> getEmpById(@PathVariable int id) {
        return eServ.getEmpById(id);
    }

    @PostMapping("/create")
    public ResponseEntity<List<Employee>> addEmp(@RequestBody Employee emp) {
        return eServ.addNewEmp(emp);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<List<Employee>> updEmp(@PathVariable int id,
                                                 @RequestBody Employee emp) {
        return eServ.updEmpById(id, emp);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delEmp(@PathVariable int id) {
        return eServ.delEmpById(id);
    }
}
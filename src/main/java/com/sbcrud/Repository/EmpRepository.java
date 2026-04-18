package com.sbcrud.Repository;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.stereotype.Repository;
import com.sbcrud.Model.Employee;

@Repository
public class EmpRepository {

    private List<Employee> eList = new ArrayList<>();

    // Initial Data
    public EmpRepository() {
        eList.add(new Employee(1, "Ro", 88000));
        eList.add(new Employee(2, "Ko", 90000));
    }

    // Get All Employees
    public List<Employee> getEmployeeList() {
        return eList;
    }

    // Get Employee by ID
    public Employee getEmpById(int id) {
        for (Employee e : eList) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    // Add Employee
    public List<Employee> newEmp(Employee emp) {
        eList.add(emp);
        return eList;
    }

    // Update Employee
    public List<Employee> updEmp(int id, Employee emp) {
        for (Employee e : eList) {
            if (e.getId() == id) {
                e.setName(emp.getName());
                e.setSalary(emp.getSalary());
                return eList;
            }
        }
        return null;
    }

    // Delete Employee
    public boolean delEmp(int id) {
        Iterator<Employee> iterator = eList.iterator();
        while (iterator.hasNext()) {
            Employee e = iterator.next();
            if (e.getId() == id) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }
}
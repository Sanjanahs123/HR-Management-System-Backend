package com.hrms.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hrms.entity.Employee;
import com.hrms.repository.EmployeeRepository;
import com.hrms.repository.LeaveRequestRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public Employee addEmployee(Employee employee) {

        return employeeRepository.save(employee);

    }

    public List<Employee> getAllEmployees() {

        return employeeRepository.findAll();

    }
    
    public Employee getEmployeeById(Long id) {

        return employeeRepository.findById(id)
                .orElse(null);
    }
    
    public Employee getEmployeeByEmail(String email) {

        return employeeRepository
                .findByEmail(email)
                .orElse(null);
    }
    
    public Employee updateEmployee(Long id, Employee updatedEmployee) {

        Employee employee = employeeRepository.findById(id)
                .orElse(null);

        if(employee != null) {

            employee.setEmployeeId(updatedEmployee.getEmployeeId());
            employee.setName(updatedEmployee.getName());
            employee.setEmail(updatedEmployee.getEmail());
            employee.setPhone(updatedEmployee.getPhone());
            employee.setDepartment(updatedEmployee.getDepartment());
            employee.setDesignation(updatedEmployee.getDesignation());
            employee.setJoiningDate(updatedEmployee.getJoiningDate());
            employee.setSalary(updatedEmployee.getSalary());
            employee.setLeaveBalance(updatedEmployee.getLeaveBalance());
            employee.setPerformanceScore(updatedEmployee.getPerformanceScore());
            employee.setAttendancePercentage(updatedEmployee.getAttendancePercentage());

            return employeeRepository.save(employee);
        }

        return null;
    }
    
    @Autowired
    private LeaveRequestRepository leaveRequestRepository;
    
    public String deleteEmployee(Long id) {

        employeeRepository.deleteById(id);

        return "Employee Deleted Successfully";
    }
    
    
}

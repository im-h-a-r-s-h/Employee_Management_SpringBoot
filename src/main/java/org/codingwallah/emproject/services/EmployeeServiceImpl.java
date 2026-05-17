package org.codingwallah.emproject.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.codingwallah.emproject.entity.EmployeeEntity;
import org.codingwallah.emproject.model.Employee;
import org.codingwallah.emproject.repository.EmployeeRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public String createEmployee(Employee employee) {
        EmployeeEntity employeeEntity = new EmployeeEntity();
        BeanUtils.copyProperties(employee, employeeEntity);
        employeeRepository.save(employeeEntity);
        return "Employee created successfully";
    }

    @Override
    public List<Employee> readEmployees() {
        List<EmployeeEntity> employeesList = employeeRepository.findAll();
        List<Employee> employees = new ArrayList<>();
        for (EmployeeEntity employeeEntity : employeesList) {
            Employee emp = new Employee();
            BeanUtils.copyProperties(employeeEntity, emp);
            employees.add(emp);
        }
        return employees;
    }

    @Override
    public Employee readEmployee(Long id) {
        Optional<EmployeeEntity> optionalEntity = employeeRepository.findById(id);
        if (optionalEntity.isEmpty()) {
            throw new RuntimeException("Employee not found with id: " + id);
        }
        EmployeeEntity employeeEntity = optionalEntity.get();
        Employee employee = new Employee();
        BeanUtils.copyProperties(employeeEntity, employee);
        return employee;
    }

    @Override
    public boolean deleteEmployee(Long id) {
        Optional<EmployeeEntity> optionalEntity = employeeRepository.findById(id);
        if (optionalEntity.isPresent()) {
            employeeRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public String updateEmployee(Long id, Employee employee) {
        Optional<EmployeeEntity> optionalEntity = employeeRepository.findById(id);
        if (optionalEntity.isEmpty()) {
            return "Employee not found with id: " + id;
        }
        EmployeeEntity employeeEntity = optionalEntity.get();
        BeanUtils.copyProperties(employee, employeeEntity, "id"); // Preserve ID
        employeeRepository.save(employeeEntity);
        return "Employee updated successfully";
    }
}

package org.codingwallah.emproject.services;

import java.util.List;

import org.codingwallah.emproject.model.Employee;

public interface EmployeeService {
    String createEmployee(Employee employee);
    List<Employee> readEmployees();
    Employee readEmployee(Long id);
    boolean deleteEmployee(Long id);
    String updateEmployee(Long id, Employee employee);
}

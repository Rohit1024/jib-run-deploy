package com.run.deploy.service;

import com.run.deploy.dto.EmployeeDTO;

import java.util.List;

public interface EmployeeServiceInterface {
    EmployeeDTO addEmployee(EmployeeDTO employeeDTO);
    List<EmployeeDTO> findAllEmployees();
    EmployeeDTO updateEmployee(Long id,EmployeeDTO employeeDTO);
    EmployeeDTO findEmployeeById(Long id);
    void deleteEmployee(Long id);
}


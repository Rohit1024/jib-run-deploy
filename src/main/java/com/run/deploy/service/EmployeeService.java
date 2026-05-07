package com.run.deploy.service;

import com.run.deploy.dto.EmployeeDTO;
import com.run.deploy.exceptions.CustomException;
import com.run.deploy.models.Employee;
import com.run.deploy.repository.EmployeeRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class EmployeeService implements EmployeeServiceInterface{
    private final EmployeeRepo employeeRepo;
    private final Environment environment;
    private final ModelMapper modelMapper;

    @Autowired
    public EmployeeService(EmployeeRepo employeeRepo, Environment environment, ModelMapper modelMapper) {
        this.employeeRepo = employeeRepo;
        this.environment = environment;
        this.modelMapper = modelMapper;
    }

    public EmployeeDTO addEmployee(EmployeeDTO employeeDTO) throws CustomException {
        Optional<Employee> optional = employeeRepo.findByEmail(employeeDTO.getEmail());
        if(optional.isPresent()) throw new CustomException(environment.getProperty("Service.EMAIL_EXIST"));
        Employee employee = modelMapper.map(employeeDTO, Employee.class);
        employeeRepo.save(employee);
        return modelMapper.map(employee, EmployeeDTO.class);
    }

    public List<EmployeeDTO> findAllEmployees() throws CustomException{
        List<Employee> employeeList = employeeRepo.findAll();
        if (employeeList.isEmpty())
            throw new CustomException(environment.getProperty("Service.NO_EMPLOYEES"));
        return employeeList.stream()
                .map(emp -> modelMapper.map(emp, EmployeeDTO.class))
                .collect(Collectors.toList());
    }

    public EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO) throws CustomException{
        employeeRepo.findById(id).orElseThrow(() ->
                new CustomException(environment.getProperty("Service.NOT_FOUND")));

        Employee employee = modelMapper.map(employeeDTO, Employee.class);
        employee.setId(id);

        employeeRepo.save(employee);
        return modelMapper.map(employee, EmployeeDTO.class);
    }

    public EmployeeDTO findEmployeeById(Long id) throws CustomException{
        Optional<Employee> optional = employeeRepo.findById(id);
        Employee employee = optional.orElseThrow(() ->
                new CustomException(environment.getProperty("Service.NOT_FOUND")));
        return modelMapper.map(employee, EmployeeDTO.class);
    }

    public void deleteEmployee(Long id) throws CustomException{
        Optional<Employee> optional = employeeRepo.findById(id);
        if (optional.isEmpty())
            throw new CustomException(environment.getProperty("Service.NOT_FOUND"));
        employeeRepo.deleteEmployeeById(id);
    }
}

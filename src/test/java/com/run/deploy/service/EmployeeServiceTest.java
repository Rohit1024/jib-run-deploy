package com.run.deploy.service;

import com.run.deploy.dto.EmployeeDTO;
import com.run.deploy.exceptions.CustomException;
import com.run.deploy.models.Employee;
import com.run.deploy.repository.EmployeeRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.core.env.Environment;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    private EmployeeRepo employeeRepo;

    @Mock
    private Environment environment;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private EmployeeService employeeService;

    private Employee employee;
    private EmployeeDTO employeeDTO;

    @BeforeEach
    void setUp() {
        employee = new Employee();
        employee.setId(1L);
        employee.setName("John Doe");
        employee.setEmail("john.doe@example.com");

        employeeDTO = new EmployeeDTO();
        employeeDTO.setId(1L);
        employeeDTO.setName("John Doe");
        employeeDTO.setEmail("john.doe@example.com");
    }

    @Test
    void addEmployee_Success() {
        when(employeeRepo.findByEmail(anyString())).thenReturn(Optional.empty());
        when(modelMapper.map(any(EmployeeDTO.class), eq(Employee.class))).thenReturn(employee);
        when(employeeRepo.save(any(Employee.class))).thenReturn(employee);
        when(modelMapper.map(any(Employee.class), eq(EmployeeDTO.class))).thenReturn(employeeDTO);

        EmployeeDTO savedEmployee = employeeService.addEmployee(employeeDTO);

        assertNotNull(savedEmployee);
        assertEquals(employeeDTO.getEmail(), savedEmployee.getEmail());
        verify(employeeRepo, times(1)).save(any(Employee.class));
    }

    @Test
    void addEmployee_EmailExists_ThrowsException() {
        when(employeeRepo.findByEmail(anyString())).thenReturn(Optional.of(employee));
        when(environment.getProperty("Service.EMAIL_EXIST")).thenReturn("Email already exists");

        assertThrows(CustomException.class, () -> employeeService.addEmployee(employeeDTO));
    }

    @Test
    void findAllEmployees_Success() {
        when(employeeRepo.findAll()).thenReturn(List.of(employee));
        when(modelMapper.map(any(Employee.class), eq(EmployeeDTO.class))).thenReturn(employeeDTO);

        List<EmployeeDTO> employees = employeeService.findAllEmployees();

        assertFalse(employees.isEmpty());
        assertEquals(1, employees.size());
    }

    @Test
    void findAllEmployees_Empty_ThrowsException() {
        when(employeeRepo.findAll()).thenReturn(Collections.emptyList());
        when(environment.getProperty("Service.NO_EMPLOYEES")).thenReturn("No employees found");

        assertThrows(CustomException.class, () -> employeeService.findAllEmployees());
    }

    @Test
    void findEmployeeById_Success() {
        when(employeeRepo.findById(anyLong())).thenReturn(Optional.of(employee));
        when(modelMapper.map(any(Employee.class), eq(EmployeeDTO.class))).thenReturn(employeeDTO);

        EmployeeDTO foundEmployee = employeeService.findEmployeeById(1L);

        assertNotNull(foundEmployee);
        assertEquals(1L, foundEmployee.getId());
    }

    @Test
    void findEmployeeById_NotFound_ThrowsException() {
        when(employeeRepo.findById(anyLong())).thenReturn(Optional.empty());
        when(environment.getProperty("Service.NOT_FOUND")).thenReturn("Employee not found");

        assertThrows(CustomException.class, () -> employeeService.findEmployeeById(1L));
    }

    @Test
    void updateEmployee_Success() {
        when(employeeRepo.findById(anyLong())).thenReturn(Optional.of(employee));
        when(modelMapper.map(any(EmployeeDTO.class), eq(Employee.class))).thenReturn(employee);
        when(employeeRepo.save(any(Employee.class))).thenReturn(employee);
        when(modelMapper.map(any(Employee.class), eq(EmployeeDTO.class))).thenReturn(employeeDTO);

        EmployeeDTO updatedEmployee = employeeService.updateEmployee(1L, employeeDTO);

        assertNotNull(updatedEmployee);
        verify(employeeRepo, times(1)).save(any(Employee.class));
    }

    @Test
    void deleteEmployee_Success() {
        when(employeeRepo.findById(anyLong())).thenReturn(Optional.of(employee));

        employeeService.deleteEmployee(1L);

        verify(employeeRepo, times(1)).deleteEmployeeById(1L);
    }

    @Test
    void deleteEmployee_NotFound_ThrowsException() {
        when(employeeRepo.findById(anyLong())).thenReturn(Optional.empty());
        when(environment.getProperty("Service.NOT_FOUND")).thenReturn("Employee not found");

        assertThrows(CustomException.class, () -> employeeService.deleteEmployee(1L));
    }
}


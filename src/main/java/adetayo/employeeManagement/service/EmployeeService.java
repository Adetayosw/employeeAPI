package adetayo.employeeManagement.service;

import adetayo.employeeManagement.dto.request.CreateEmployeeRequest;
import adetayo.employeeManagement.dto.request.PartialUpdateEmployeeRequest;
import adetayo.employeeManagement.dto.request.UpdateEmployeeRequest;
import adetayo.employeeManagement.dto.response.EmployeeResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface EmployeeService {

    EmployeeResponse createEmployee(CreateEmployeeRequest request);
    Page<EmployeeResponse> getAllEmployees(String department, Pageable pageable);
    EmployeeResponse findEmployeeById(Long id);
    EmployeeResponse updateEmployee(Long id, UpdateEmployeeRequest request);
    EmployeeResponse partialUpdateEmployee(Long id, PartialUpdateEmployeeRequest request);
    void deleteEmployee(Long id);
}


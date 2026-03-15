package adetayo.employeeManagement.service;

import adetayo.employeeManagement.dto.request.CreateEmployeeRequest;
import adetayo.employeeManagement.dto.request.PartialUpdateEmployeeRequest;
import adetayo.employeeManagement.dto.request.UpdateEmployeeRequest;
import adetayo.employeeManagement.dto.response.EmployeeResponse;

import java.util.List;

public interface EmployeeService {

    EmployeeResponse createEmployee(CreateEmployeeRequest request);
    List<EmployeeResponse> getAllEmployees(String department);
    EmployeeResponse findEmployeeById(Long id);
    EmployeeResponse updateEmployee(Long id, UpdateEmployeeRequest request);
    EmployeeResponse partialUpdateEmployee(Long id, PartialUpdateEmployeeRequest request);
    void deleteEmployee(Long id);
}


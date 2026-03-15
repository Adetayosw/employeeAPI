package adetayo.employeeManagement.controller;


import adetayo.employeeManagement.dto.request.CreateEmployeeRequest;
import adetayo.employeeManagement.dto.request.PartialUpdateEmployeeRequest;
import adetayo.employeeManagement.dto.request.UpdateEmployeeRequest;
import adetayo.employeeManagement.dto.response.EmployeeResponse;
import adetayo.employeeManagement.dto.response.PageResponse;
import adetayo.employeeManagement.response.ApiResponse;
import adetayo.employeeManagement.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeResponse>> createEmployee(
            @Valid @RequestBody CreateEmployeeRequest request
            ){
        System.out.println("createEmployee");
        EmployeeResponse employeeResponse = employeeService.createEmployee(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.success("Employee Created", employeeResponse)
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<EmployeeResponse>>> getAllEmployee(
            @RequestParam(required = false) String dept,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir
    ){
        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<EmployeeResponse> employees = employeeService.getAllEmployees(dept, pageable);
        return ResponseEntity.ok(ApiResponse.success("Employee List", PageResponse.from(employees)));

    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponse>> getEmployeeById(
            @PathVariable Long id
    ){
        EmployeeResponse employee = employeeService.findEmployeeById(id);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("Employee Details", employee));
    }
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponse>> partialUpdateEmployee(
            @PathVariable Long id,
            @Valid
            @RequestBody PartialUpdateEmployeeRequest request
    ){
        EmployeeResponse updatedEmployee = employeeService.partialUpdateEmployee(id, request);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("Employee Updated", updatedEmployee));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponse>> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody UpdateEmployeeRequest request
    ){
        EmployeeResponse updatedEmployee = employeeService.updateEmployee(id, request);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("Employee Updated", updatedEmployee));
    }

    @DeleteMapping("/{id}")
    public void deleteEmployee(
            @PathVariable Long id
    ){
        employeeService.deleteEmployee(id);
    }
}

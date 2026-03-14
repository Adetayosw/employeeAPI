package adetayo.employeeManagement.controller;


import adetayo.employeeManagement.dto.request.CreateEmployeeRequest;
import adetayo.employeeManagement.dto.response.EmployeeResponse;
import adetayo.employeeManagement.response.ApiResponse;
import adetayo.employeeManagement.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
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
    public ResponseEntity<ApiResponse<List<EmployeeResponse>>> getEmployee(
            @RequestParam(required = false) String department
    ){
        List<EmployeeResponse> employees = employeeService.getAllEmployees(department);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("Employee List", employees));

    }
}

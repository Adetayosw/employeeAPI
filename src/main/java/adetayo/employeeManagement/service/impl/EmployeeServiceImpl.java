package adetayo.employeeManagement.service.impl;

import adetayo.employeeManagement.dto.mapper.EmployeeMapper;
import adetayo.employeeManagement.dto.request.CreateEmployeeRequest;
import adetayo.employeeManagement.dto.request.PartialUpdateEmployeeRequest;
import adetayo.employeeManagement.dto.request.UpdateEmployeeRequest;
import adetayo.employeeManagement.dto.response.EmployeeResponse;
import adetayo.employeeManagement.entity.Employee;
import adetayo.employeeManagement.exception.DuplicateEmailException;
import adetayo.employeeManagement.exception.ResourceNotFoundException;
import adetayo.employeeManagement.repository.EmployeeRepository;
import adetayo.employeeManagement.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;


    @Override
    public EmployeeResponse createEmployee(CreateEmployeeRequest request){
        if(employeeRepository.existsByEmail(request.getEmail())){
            throw new DuplicateEmailException(request.getEmail());
        }

        Employee employee = employeeMapper.toEntity(request);
        Employee savedEmployee = employeeRepository.save(employee);
        return employeeMapper.toResponse(savedEmployee);
    }

    @Override
    public Page<EmployeeResponse> getAllEmployees(String department, Pageable pageable) {
        Page<Employee> employees = (department != null && !department.isEmpty())
                ? employeeRepository.findByDepartmentIgnoreCase(department, pageable)
                : employeeRepository.findAll(pageable);

        return employees.map(employeeMapper::toResponse);
    }

    @Override
    public EmployeeResponse findEmployeeById(Long id){
        Employee employee = findEmployeeOrThrow(id);
        return employeeMapper.toResponse(employee);
    }

    @Override
    public EmployeeResponse updateEmployee(Long id, UpdateEmployeeRequest request){
      Employee employee = findEmployeeOrThrow(id);

       if(employeeRepository.existsByEmailAndIdNot(request.getEmail(), id)){
           throw new DuplicateEmailException(request.getEmail());
       }
       employee.setFirstName(request.getFirstName());
       employee.setLastName(request.getLastName());
       employee.setEmail(request.getEmail());
       employee.setDepartment(request.getDepartment());
       employee.setJobTitle(request.getJobTitle());
       employee.setSalary(request.getSalary());
       employee.setPhoneNumber(request.getPhoneNumber());
       Employee updatedEmployee = employeeRepository.save(employee);
       return employeeMapper.toResponse(updatedEmployee);
    }

    @Override
    public EmployeeResponse partialUpdateEmployee(Long id, PartialUpdateEmployeeRequest request){
        Employee employee = findEmployeeOrThrow(id);
        if(request.getEmail() != null){

        if(employeeRepository.existsByEmailAndIdNot(request.getEmail(), id)){
            throw new DuplicateEmailException(request.getEmail());
        }
        employee.setEmail(request.getEmail());
        }
        if(request.getFirstName() != null) employee.setFirstName(request.getFirstName());
        if(request.getLastName() != null) employee.setLastName(request.getLastName());
        if(request.getJobTitle() != null) employee.setJobTitle(request.getJobTitle());
        if(request.getSalary() != null) employee.setSalary(request.getSalary());
        if(request.getDepartment() != null) employee.setDepartment(request.getDepartment());
        if(request.getPhoneNumber() != null) employee.setPhoneNumber(request.getPhoneNumber());
        Employee updatedEmployee = employeeRepository.save(employee);
        return employeeMapper.toResponse(updatedEmployee);
    }
    @Override
    public void deleteEmployee(Long id) {
        findEmployeeOrThrow(id);
        employeeRepository.deleteById(id);
    }


    private Employee findEmployeeOrThrow(Long id){
        return employeeRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Employee ",id));
    }
}

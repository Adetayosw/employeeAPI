package adetayo.employeeManagement.dto.mapper;

import adetayo.employeeManagement.dto.request.CreateEmployeeRequest;
import adetayo.employeeManagement.dto.response.EmployeeResponse;
import adetayo.employeeManagement.entity.Employee;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    Employee toEntity(CreateEmployeeRequest request);

    EmployeeResponse toResponse(Employee employee);
}

//@Component
//public class EmployeeMapper {
//
//    public Employee toEntity(CreateEmployeeRequest request){
//        return Employee.builder()
//        .firstName(request.getFirstName())
//                .lastName(request.getLastName())
//                .email(request.getEmail())
//                .salary(request.getSalary())
//                .department(request.getDepartment())
//                .jobTitle(request.getJobTitle())
//                .phoneNumber(request.getPhoneNumber())
//                .build();
//    }
//    public EmployeeResponse toResponse(Employee employee) {
//        return EmployeeResponse.builder()
//                .id(employee.getId())
//                .firstName(employee.getFirstName())
//                .lastName(employee.getLastName())
//                .email(employee.getEmail())
//                .department(employee.getDepartment())
//                .jobTitle(employee.getJobTitle())
//                .salary(employee.getSalary())
//                .phoneNumber(employee.getPhoneNumber())
//                .createdAt(employee.getCreatedAt())
//                .updatedAt(employee.getUpdatedAt())
//                .build();
//    }
//}

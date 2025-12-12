package com.example.first_API.EmployeeMapper;

import com.example.first_API.dto.EmployeeDto;
import com.example.first_API.entity.Employee;

public class EmployeeMapper {
    public static EmployeeDto mapToEmployeeDto(Employee employee){
        return new EmployeeDto(
          employee.getId(),
                employee.getFirstname(),
                employee.getLastName(),
                employee.getEmail()

        );
    }
    public static Employee mapToEmployee(EmployeeDto employeeDto){
        return new Employee(
          employeeDto.getId(),
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail()
        );
    }
}

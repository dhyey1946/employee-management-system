
package com.dhyey.ems.dto;

import com.dhyey.ems.entity.Employee;
import com.dhyey.ems.entity.Role;

public record EmployeeResponse(
        Long id,
        String username,
        String firstName,
        String lastName,
        String email,
        String phone,
        Role role,
        boolean enabled
) {

    public static EmployeeResponse from(Employee employee) {

        return new EmployeeResponse(
                employee.getId(),
                employee.getUsername(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail(),
                employee.getPhone(),
                employee.getRole(),
                employee.isEnabled()
        );
    }
}

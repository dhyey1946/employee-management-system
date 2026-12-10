
package com.dhyey.ems.service;

import com.dhyey.ems.dto.EmployeeRequest;
import com.dhyey.ems.dto.EmployeeResponse;
import com.dhyey.ems.entity.Role;

import java.util.List;

public interface EmployeeService {

    EmployeeResponse register(
            EmployeeRequest request,
            boolean superuser
    );

    List<EmployeeResponse> getAllEmployees();

    List<EmployeeResponse> searchEmployees(
            Long id,
            String username,
            String firstName,
            String lastName,
            String email,
            String phone,
            Role role,
            Boolean enabled,
            String keyword
    );

    EmployeeResponse getEmployee(Long id);

    EmployeeResponse getByUsername(String username);

    EmployeeResponse update(
            Long id,
            EmployeeRequest request,
            boolean superuser
    );

    void delete(Long id);
}

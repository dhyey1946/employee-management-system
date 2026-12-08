
package com.dhyey.ems.service;

import com.dhyey.ems.dto.EmployeeRequest;
import com.dhyey.ems.dto.EmployeeResponse;

import java.util.List;

public interface EmployeeService {

    EmployeeResponse register(
            EmployeeRequest request,
            boolean superuser
    );

    List<EmployeeResponse> getAllEmployees();

    EmployeeResponse getEmployee(Long id);

    EmployeeResponse getByUsername(String username);

    EmployeeResponse update(
            Long id,
            EmployeeRequest request,
            boolean superuser
    );

    void delete(Long id);
}

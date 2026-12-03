
package com.dhyey.ems.controller;

import com.dhyey.ems.entity.Employee;
import com.dhyey.ems.entity.Role;
import com.dhyey.ems.repository.EmployeeRepository;
import com.dhyey.ems.service.SetupService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/superuser")
public class SuperuserController {

    private final EmployeeRepository employeeRepository;
    private final SetupService setupService;

    public SuperuserController(
            EmployeeRepository employeeRepository,
            SetupService setupService
    ) {
        this.employeeRepository = employeeRepository;
        this.setupService = setupService;
    }

    @GetMapping("/dashboard")
    public Map<String, Object> dashboard() {

        return Map.of(
                "message", "Welcome to Superuser Dashboard",
                "setupCompleted", setupService.isSetupCompleted(),
                "totalEmployees", employeeRepository.count(),
                "totalSuperusers",
                employeeRepository.countByRole(Role.SUPERUSER),
                "totalAdmins",
                employeeRepository.countByRole(Role.ADMIN),
                "totalRegularEmployees",
                employeeRepository.countByRole(Role.EMPLOYEE)
        );
    }

    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {

        return employeeRepository.findAll();
    }
}

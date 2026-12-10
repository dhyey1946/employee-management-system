
package com.dhyey.ems.controller;

import com.dhyey.ems.dto.EmployeeRequest;
import com.dhyey.ems.dto.EmployeeResponse;
import com.dhyey.ems.entity.Role;
import com.dhyey.ems.service.EmployeeService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    private boolean isSuperuser(Authentication authentication) {
        return authentication.getAuthorities()
                .stream()
                .anyMatch(a -> a.getAuthority()
                        .equals("ROLE_SUPERUSER"));
    }

    @PostMapping
    public ResponseEntity<EmployeeResponse> register(
            @Valid @RequestBody EmployeeRequest request,
            Authentication authentication
    ) {

        EmployeeResponse employee = employeeService.register(
                request,
                isSuperuser(authentication)
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(employee);
    }

    // GET ALL EMPLOYEES + ADVANCED SEARCH

    @GetMapping
    public List<EmployeeResponse> getAllEmployees(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) Role role,
            @RequestParam(required = false) Boolean enabled,
            @RequestParam(required = false) String keyword
    ) {

        return employeeService.searchEmployees(
                id,
                username,
                firstName,
                lastName,
                email,
                phone,
                role,
                enabled,
                keyword
        );
    }

    @GetMapping("/{id}")
    public EmployeeResponse getEmployee(
            @PathVariable Long id
    ) {

        return employeeService.getEmployee(id);
    }

    @GetMapping("/me")
    public EmployeeResponse myProfile(
            Authentication authentication
    ) {

        return employeeService.getByUsername(
                authentication.getName()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponse> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequest request,
            Authentication authentication
    ) {

        EmployeeResponse updated = employeeService.update(
                id,
                request,
                isSuperuser(authentication)
        );

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteEmployee(
            @PathVariable Long id
    ) {

        employeeService.delete(id);

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Employee deleted successfully"
                )
        );
    }
}

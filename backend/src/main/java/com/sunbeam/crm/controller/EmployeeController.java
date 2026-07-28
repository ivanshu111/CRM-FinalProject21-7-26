package com.sunbeam.crm.controller;

import com.sunbeam.crm.dto.ResignationRequestDto;
import com.sunbeam.crm.service.AdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final AdminService adminService;

    @PostMapping("/resign")
    @PreAuthorize("hasRole('EMPLOYEE')")
    public ResponseEntity<?> submitResignation(@Valid @RequestBody ResignationRequestDto dto) {
        adminService.submitResignation(dto);
        return ResponseEntity.ok("Resignation request submitted successfully");
    }

    @PostMapping("/request-unblock")
    @PreAuthorize("hasRole('EMPLOYEE')")
    public ResponseEntity<?> requestUnblock(@RequestBody java.util.Map<String, String> body) {
        String reason = body.get("reason");
        adminService.requestUnblock(reason);
        return ResponseEntity.ok("Unblock request submitted successfully");
    }

    @GetMapping("/analytics/conversion-rate/{employeeId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
    public ResponseEntity<Double> getConversionRateByEmployee(@PathVariable Integer employeeId) {
        double conversionRate = adminService.getConversionRateByEmployee(employeeId);
        return ResponseEntity.ok(conversionRate);
    }
}

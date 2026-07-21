package com.sunbeam.crm.dto;

import com.sunbeam.crm.entity.Role;
import com.sunbeam.crm.entity.EmployeeStatus;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class EmployeeResponseDto {
    private Integer id;
    private String name;
    private String email;
    private Role role;
    private String created_at;
    private EmployeeStatus employeeStatus;
    
    private String resignationReason;
    private LocalDateTime resignationRequestedAt;
    private LocalDate lastWorkingDate;
    private LocalDateTime resignationApprovedAt;
    private String resignationApprovedByEmail;
    
    private String blockedReason;
    private LocalDateTime blockedAt;
    private LocalDateTime blockedUntil;
    private boolean blockRemovalRequested;
    private String blockRemovalReason;
    
    private LocalDateTime deletedAt;
    private String deletedByEmail;
}

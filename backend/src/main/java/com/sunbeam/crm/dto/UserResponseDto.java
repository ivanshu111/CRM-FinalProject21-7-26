package com.sunbeam.crm.dto;

import com.sunbeam.crm.entity.Role;
import com.sunbeam.crm.entity.EmployeeStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponseDto {
    private Integer id;
    private String name;
    private String email;
    private Role role;
    private LocalDateTime createdAt;
    private EmployeeStatus employeeStatus;
    private boolean blockRemovalRequested;
    private String blockRemovalReason;
    private String blockedReason;
    private LocalDateTime blockedAt;
    private LocalDateTime blockedUntil;
}

package com.sunbeam.crm.service;

import com.sunbeam.crm.dto.*;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AdminService {
    List<EmployeeResponseDto> getAllEmployees();
    EmployeeResponseDto getEmployeeById(Integer id);
    Page<CustomerResponseDto> getAllCustomers(String search, Pageable pageable);
    List<CustomerResponseDto> getAllCustomersOfEmployee(Integer id);
    List<InteractionResponseDto> getAllInteractions();

    double getConversionRate();
    BestEmployeeDto getBestPerformingEmployee();
    double getConversionRateByEmployee(Integer employeeId);

    // Employee Resignation
    void submitResignation(ResignationRequestDto requestDto);
    List<EmployeeResponseDto> getResignationRequests();
    void approveResignation(Integer employeeId);
    void rejectResignation(Integer employeeId);

    // Employee Blocking
    void blockEmployee(Integer employeeId, BlockRequestDto requestDto);
    void unblockEmployee(Integer employeeId);
    void requestUnblock(String reason);
    List<EmployeeResponseDto> getBlockedEmployees();

    // Employee Access Requests
    List<EmployeeResponseDto> getPendingAccessRequests();
    void approveAccessRequest(Integer employeeId);
    void rejectAccessRequest(Integer employeeId);

    // Employee Soft Deletion
    void softDeleteEmployee(Integer employeeId);
    List<EmployeeResponseDto> getDeletedEmployees();
    void restoreEmployee(Integer employeeId);


}


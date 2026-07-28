package com.sunbeam.crm.service;

import com.sunbeam.crm.dto.RegisterRequest;
import com.sunbeam.crm.dto.UpdatePasswordRequestDto;
import com.sunbeam.crm.dto.UserResponseDto;

public interface AuthService {
    void register(RegisterRequest registerRequest);
    void requestAccess(RegisterRequest registerRequest);
    UserResponseDto getProfile();
    void updatePassword(UpdatePasswordRequestDto dto);
}

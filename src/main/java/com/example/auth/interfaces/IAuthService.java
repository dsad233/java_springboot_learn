package com.example.auth.interfaces;

import com.example.auth.dto.request.CreateUserDto;
import com.example.auth.dto.request.SigninDto;
import com.example.auth.dto.response.ResponseTokenDto;

public interface IAuthService {
    void create(CreateUserDto createUserDto);
    ResponseTokenDto login(SigninDto signinDto);
    void loginOut(String id);
}

package com.sms.service;

import com.sms.dto.LoginRequest;

import com.sms.dto.RegisterRequest;

import com.sms.entity.User;

public interface UserService {

    String register(RegisterRequest request);
    
    User login(LoginRequest request);
}
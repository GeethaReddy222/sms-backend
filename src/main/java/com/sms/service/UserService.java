package com.sms.service;

import com.sms.dto.RegisterRequest;

public interface UserService {

    String register(RegisterRequest request);

}
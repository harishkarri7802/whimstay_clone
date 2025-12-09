package com.whimstay.service;

import com.whimstay.dto.RegisterRequest;
import com.whimstay.dto.UserDto;
import com.whimstay.dto.UserInternalDto;

public interface UserService {
    public UserInternalDto getUserByEmail(String email);
    public boolean register(RegisterRequest registerRequest);
}

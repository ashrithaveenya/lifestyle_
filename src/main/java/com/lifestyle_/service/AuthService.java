package com.lifestyle_.service;

import com.lifestyle_.dto.*;
import com.lifestyle_.request.*;

public interface AuthService {

    UserDTO register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

    void logout(String token);

    boolean validateToken(String token);

}
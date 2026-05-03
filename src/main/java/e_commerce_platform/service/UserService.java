package e_commerce_platform.service;

import e_commerce_platform.dto.LoginRequest;
import e_commerce_platform.dto.Response;
import e_commerce_platform.dto.UserDto;

public interface UserService {

    Response registerUser(UserDto registrationRequest);

    Response loginUser(LoginRequest loginRequest);

}

package e_commerce_platform.controller;

import e_commerce_platform.dto.LoginRequest;
import e_commerce_platform.dto.Response;
import e_commerce_platform.dto.UserDto;
import e_commerce_platform.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/auth")
public class AuthController {


    private final AuthService service;

    @Autowired
    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<Response> registerUser(@RequestBody UserDto registrationRequest){
        System.out.println("Received Registration Request: " + registrationRequest);

        Response response = service.registerUser(registrationRequest); // Call service method

        System.out.println("Response: " + response); // Log the response before returning it

        return ResponseEntity.ok(response); // Return the response
    }
    @PostMapping("/login")
    public ResponseEntity<Response> loginUser(@RequestBody LoginRequest loginRequest){
        return ResponseEntity.ok(service.loginUser(loginRequest));
    }
}

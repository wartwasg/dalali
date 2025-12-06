package com.fintech.dalali.controller;

import com.fintech.dalali.dto.LoginRequestBody;
import com.fintech.dalali.dto.RegisterRequestBody;
import com.fintech.dalali.services.LoginAndRegisterServices;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth")
public class LoginAndRegisterController {

    private final LoginAndRegisterServices loginAndRegisterServices;

    public LoginAndRegisterController(LoginAndRegisterServices loginAndRegisterServices) {
        this.loginAndRegisterServices = loginAndRegisterServices;
    }

    @PostMapping("/login")
    public ResponseEntity<?> registerUser(@RequestBody LoginRequestBody customRequestBody) {
         return loginAndRegisterServices.login(customRequestBody);
    }
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequestBody customRequestBody) {
         return loginAndRegisterServices.register(customRequestBody);
    }
}

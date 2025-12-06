package com.fintech.dalali.services;

import com.fintech.dalali.dto.CustomResponseBody;
import com.fintech.dalali.dto.LoginRequestBody;
import com.fintech.dalali.dto.RegisterRequestBody;
import com.fintech.dalali.error.UserAlreadyExists;
import com.fintech.dalali.error.UserNotFound;
import com.fintech.dalali.error.WrongPassword;
import com.fintech.dalali.model.User;
import com.fintech.dalali.repositories.UserRepository;
import com.fintech.dalali.security.JwtUtil;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LoginAndRegisterServices {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public LoginAndRegisterServices(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }
    public ResponseEntity<?> login(LoginRequestBody customRequestBody) {
            User user = userRepository.findUserByEmail(customRequestBody.getEmail());
            if (user != null) {
                if (passwordEncoder.matches(customRequestBody.getPassword(), user.getPassword())) {
                       String token = jwtUtil.generateToken(user);
                       return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE,generateCookie(token))
                               .body(new CustomResponseBody("Successful login","The account is secured",token,"success"));
                }
                else {
                    throw new WrongPassword("Wrong password");
                }
            }
            else {
                throw new UserNotFound("User not found");
            }
    }
    public ResponseEntity<?> register(RegisterRequestBody customRequestBody) {
        User user = userRepository.findUserByEmail(customRequestBody.getEmail());
        if (user == null) {
            customRequestBody.setPassword(passwordEncoder.encode(customRequestBody.getPassword()));
            User newUser = new User(customRequestBody.getName(),customRequestBody.getPassword(), customRequestBody.getEmail(),  customRequestBody.getRole());
            userRepository.save(newUser);
            return ResponseEntity.ok().body(new CustomResponseBody("Successful register","The account is secured","please login to get the token","success"));
        }
        else {
            throw new UserAlreadyExists("User already exists");
        }
    }
    public String generateCookie(String token) {
        return ResponseCookie.from("jwt",token)
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(86400)
                .sameSite("Strict")
                .build()
                .toString();
    }
}

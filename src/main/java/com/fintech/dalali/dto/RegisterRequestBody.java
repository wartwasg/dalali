package com.fintech.dalali.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegisterRequestBody {
   String email;
   String name;
   String password;
   String role;
}

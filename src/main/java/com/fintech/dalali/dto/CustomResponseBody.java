package com.fintech.dalali.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomResponseBody {
    private String message;
    private String data;
    private String access_token;
    private String status;
}

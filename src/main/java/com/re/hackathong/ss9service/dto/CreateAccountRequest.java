package com.re.hackathong.ss9service.dto;

import lombok.Data;

@Data
public class CreateAccountRequest {

    private Long userId;

    private Double balance;
}

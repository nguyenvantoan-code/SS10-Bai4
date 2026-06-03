package com.re.hackathong.ss9service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class Ss9ServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(Ss9ServiceApplication.class, args);
    }
}
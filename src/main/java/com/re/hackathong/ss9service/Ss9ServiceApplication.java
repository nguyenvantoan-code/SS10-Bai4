package com.re.hackathong.ss9service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class Ss9ServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(Ss9ServiceApplication.class, args);
    }
}
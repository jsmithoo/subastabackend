package com.example.subastabackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@EnableTransactionManagement
@SpringBootApplication
public class SubastabackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(SubastabackendApplication.class, args);
    }

}

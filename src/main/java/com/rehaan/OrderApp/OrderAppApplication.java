package com.rehaan.OrderApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OrderAppApplication {

    public static void main(String[] args) {

        SpringApplication.run(
                OrderAppApplication.class,
                args
        );

        System.out.println("""
                =====================================
                ORDER APP STARTED
                Running on localhost:8080
                PostgreSQL is Connected
                =====================================
                """);
    }
}
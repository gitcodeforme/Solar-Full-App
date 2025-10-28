package com.shreesolar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.shreesolar")
public class ShreeSolarBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(ShreeSolarBackendApplication.class, args);
        System.out.println("🚀 Shree Solar Backend is running...");
    }
}

package com.disasterrelief.disasterrelief;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude = { SecurityAutoConfiguration.class })
public class DisasterReliefApplication {

    public static void main(String[] args) {
        SpringApplication.run(DisasterReliefApplication.class, args);

        System.out.println("\n===========================================");
        System.out.println("   Disaster Relief System is Running!      ");
        System.out.println("   Port: 8085                              ");
        System.out.println("   H2 Console: http://localhost:8085/h2-console ");
        System.out.println("===========================================\n");
    }
}
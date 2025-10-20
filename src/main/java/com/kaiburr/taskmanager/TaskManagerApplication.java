package com.kaiburr.taskmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for Task Manager REST API
 * Kaiburr Assessment - Task 1
 * 
 * @SpringBootApplication is a convenience annotation that combines:
 *   @Configuration - Marks this class as a configuration class
 *   @EnableAutoConfiguration - Enables Spring Boot auto-configuration
 *   @ComponentScan - Scans for Spring components in this package and sub-packages
 */
@SpringBootApplication
public class TaskManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaskManagerApplication.class, args);
        
        // Print startup message
        System.out.println("\n" + "=".repeat(70));
        System.out.println("         TASK MANAGER API - KAIBURR ASSESSMENT");
        System.out.println("=".repeat(70));
        System.out.println("✓ Application started successfully!");
        System.out.println("✓ Server running on: http://localhost:8080");
        System.out.println("✓ API Base URL: http://localhost:8080/api/tasks");
        System.out.println("✓ MongoDB: localhost:27017");
        System.out.println("✓ Database: kaiburr_taskmanager");
        System.out.println("=".repeat(70) + "\n");
    }
}
package com.pm.patientmanagementbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@SpringBootApplication
public class PatientManagementBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(PatientManagementBackendApplication.class, args);
    }
}

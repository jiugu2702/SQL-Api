package com.example.telcel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TelcelApplication {

    public static void main(String[] args) {
        SpringApplication.run(TelcelApplication.class, args);
    }
}

// http://localhost:8080/api/smartphones
// http://localhost:8080/api/clientes
// http://localhost:8080/api/ventas
// http://localhost:8080/api/detalles-ventas
package com.dtm.dtmweb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DtmWebApplication {
    public static void main(String[] args) {
        SpringApplication.run(DtmWebApplication.class, args);
        System.out.println("Server is running...");

    }

}
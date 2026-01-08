package com.sdiig.monolithe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class MonolitheApplication {
    public static void main(String[] args) {
        SpringApplication.run(MonolitheApplication.class, args);
    }
}
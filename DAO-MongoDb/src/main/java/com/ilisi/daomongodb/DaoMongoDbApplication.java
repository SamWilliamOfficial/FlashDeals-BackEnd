package com.ilisi.daomongodb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class DaoMongoDbApplication {

    public static void main(String[] args) {
        SpringApplication.run(DaoMongoDbApplication.class, args);
    }

}

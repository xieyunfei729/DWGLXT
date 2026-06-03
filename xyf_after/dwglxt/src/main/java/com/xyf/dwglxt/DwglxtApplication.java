package com.xyf.dwglxt;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.xyf.dwglxt.mapper")

public class DwglxtApplication {

    public static void main(String[] args) {
        SpringApplication.run(DwglxtApplication.class, args);
    }

}

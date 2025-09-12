package com.itheima.derm05;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan( basePackages = {"com.itheima.derm05.mapper"})
public class Derm05Application {

    public static void main(String[] args) {
        SpringApplication.run(Derm05Application.class, args);
    }

}

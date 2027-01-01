package com.itxinfei.review;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author itxinfei（心飞为你飞）
 * 心飞点评
 */
@MapperScan("com.itxinfei.review.mapper")
@SpringBootApplication
public class DpApplication {
    public static void main(String[] args) {
        SpringApplication.run(DpApplication.class, args);
    }
}

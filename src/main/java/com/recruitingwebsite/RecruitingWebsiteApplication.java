package com.recruitingwebsite;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@MapperScan("com.recruitingwebsite.mapper")
@SpringBootApplication
public class RecruitingWebsiteApplication {

    public static void main(String[] args) {
        SpringApplication.run(RecruitingWebsiteApplication.class, args);
    }

}

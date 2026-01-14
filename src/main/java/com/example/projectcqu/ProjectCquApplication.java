package com.example.projectcqu;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.projectcqu.domain.user.mapper")
public class ProjectCquApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProjectCquApplication.class, args);
                System.out.println("hello world");
    }

}

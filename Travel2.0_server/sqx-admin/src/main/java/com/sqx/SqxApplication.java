package com.sqx;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;

@MapperScan(basePackages = {
        "com.sqx.domain.repository.mapper",
        "com.sqx.travel.**.mapper"
})
@EnableScheduling
@SpringBootApplication
@EnableAspectJAutoProxy(exposeProxy = true)
public class SqxApplication {
    public static void main(String[] args) {
        SpringApplication.run(SqxApplication.class, args);
    }
}

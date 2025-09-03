package com.example.smartnotes;

import com.baomidou.mybatisplus.autoconfigure.MybatisPlusAutoConfiguration;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication
@MapperScan("com.example.smartnotes.mapper")
public class SmartNotesApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmartNotesApplication.class, args);
    }

}
    
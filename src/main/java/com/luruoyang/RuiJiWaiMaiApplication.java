package com.luruoyang;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.luruoyang.delivery.mapper")
//@ServletComponentScan // servlet组件扫描:
public class RuiJiWaiMaiApplication {

  public static void main(String[] args) {
    SpringApplication.run(RuiJiWaiMaiApplication.class, args);
  }
}

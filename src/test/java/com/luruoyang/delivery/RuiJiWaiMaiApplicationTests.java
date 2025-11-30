package com.luruoyang.delivery;

import com.luruoyang.delivery.domain.entity.Employee;
import com.luruoyang.delivery.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
class RuiJiWaiMaiApplicationTests {

    @Test
    void contextLoads() {
    }

    @Autowired
    EmployeeService employeeService;

    @Test
    public void genEmployees() {
        int i = 2;
        Employee employee;
        do {
            employee = new Employee();
            employee.setName("name" + i);
            employee.setUsername("username" + i);
            employee.setPassword("e10adc3949ba59abbe56e057f20f883e");
            employee.setPhone("18812341234");
            employee.setSex("1");
            employee.setIdNumber("412824111111111111");
            employee.setStatus(1);
        } while (i++ < 10000);

    }

}

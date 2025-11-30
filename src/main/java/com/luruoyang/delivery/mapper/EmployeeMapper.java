package com.luruoyang.delivery.mapper;


import com.luruoyang.delivery.domain.entity.Employee;

import java.util.List;

/**
 * @author luruoyang
 */
public interface EmployeeMapper {
  Employee findEmployeeById(Long id);

  int saveEmployee(Employee employee);

  List<Employee> findAll(Employee employee);

  Employee findEmployeeByUserName(String username);

  int updateEmployee(Employee employee);
}

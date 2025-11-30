package com.luruoyang.delivery.service;

import com.luruoyang.delivery.common.Result;
import com.luruoyang.delivery.domain.entity.Employee;
import com.luruoyang.delivery.domain.vo.PageResponseVo;

/**
 * @author luruoyang
 */
public interface EmployeeService {
  Employee login(Employee employee);

  Boolean updateEmployee(Employee employee);

  Employee findEmployeeById(Long id);

  Boolean saveEmployee(Employee entity);

  PageResponseVo<Employee> findEmployeePage(Integer pageNo, Integer pageSize, String name);
}

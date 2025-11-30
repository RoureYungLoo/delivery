package com.luruoyang.delivery.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.luruoyang.delivery.common.BaseContext;
import com.luruoyang.delivery.common.Result;
import com.luruoyang.delivery.domain.vo.PageResponseVo;
import com.luruoyang.delivery.enums.BusinessEnum;
import com.luruoyang.delivery.enums.StatusEnum;
import com.luruoyang.delivery.service.EmployeeService;
import com.luruoyang.delivery.domain.entity.Employee;
import com.luruoyang.delivery.mapper.EmployeeMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
public class EmployeeServiceImpl implements EmployeeService {

  @Autowired
  private EmployeeMapper employeeMapper;

  @Override
  public Employee login(Employee employee) {
    Employee byId = employeeMapper.findEmployeeByUserName(employee.getUsername());
    if (byId.getPassword().equals(DigestUtils.md5DigestAsHex(employee.getPassword().getBytes(StandardCharsets.UTF_8)))) {
      byId.setPassword("");
    }
    return byId;
  }

  @Override
  public Boolean updateEmployee(Employee employee) {
    employee.setUpdateTime(LocalDateTime.now());
    employee.setUpdateUser(BaseContext.getTl().toString());
    return employeeMapper.updateEmployee(employee) == 1;
  }

  @Override
  public Employee findEmployeeById(Long id) {
    return employeeMapper.findEmployeeById(id);
  }

  @Override
  public Boolean saveEmployee(Employee employee) {
    employee.setStatus(StatusEnum.ENABLED.getCode());
    employee.setCreateTime(LocalDateTime.now());
    employee.setUpdateTime(LocalDateTime.now());
    employee.setCreateUser(BaseContext.getTl().toString());
    employee.setUpdateUser(BaseContext.getTl().toString());
    return employeeMapper.saveEmployee(employee) == 1;
  }

  @Override
  public PageResponseVo<Employee> findEmployeePage(Integer pageNo, Integer pageSize, String name) {
    PageHelper.startPage(pageNo, pageSize, name);
    Employee employee = new Employee();
    employee.setName(name);
    List<Employee> employeeList = employeeMapper.findAll(employee);
    PageInfo<Employee> pageInfo = new PageInfo<>(employeeList);
    return PageResponseVo.of(pageInfo);
  }
}

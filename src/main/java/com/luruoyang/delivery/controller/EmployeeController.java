package com.luruoyang.delivery.controller;

import com.luruoyang.delivery.common.Result;
import com.luruoyang.delivery.domain.entity.Employee;
import com.luruoyang.delivery.domain.vo.PageResponseVo;
import com.luruoyang.delivery.service.EmployeeService;
import io.swagger.annotations.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/**
 * @author luruoyang
 */
@RestController
@RequestMapping("/employee")
@Slf4j
@Api(tags = "员工管理")
public class EmployeeController {


  @Autowired
  private EmployeeService employeeService;

  @Autowired
  private HttpServletRequest request;

  @ApiOperation("员工登录")
  @PostMapping("/login")
  public Result<Employee> login(@RequestBody Employee employee) {
    Employee emp = employeeService.login(employee);

    if (emp != null) {
      HttpSession session = request.getSession();
      Long userId = emp.getId();
      session.setAttribute("employee", userId);
      log.info("======================== session set userId: {}", userId);
    }

    return Result.success(emp);
  }

  @ApiOperation("员工登出")
  @PostMapping("/logout")
  public Result logout() {
    request.getSession().removeAttribute("employee");
    return Result.success("logout success");
  }

  @ApiOperation("添加员工")
  @PostMapping
  public Result<Boolean> addEmployee(@RequestBody Employee employee) {
    String digest = DigestUtils.md5DigestAsHex("123456".getBytes());
    employee.setPassword(digest);
    return Result.success(employeeService.saveEmployee(employee));
  }

  @ApiOperation("条件分页查询")
  @GetMapping("/page")
  public Result<PageResponseVo<Employee>> page(Integer pageNo, Integer pageSize, String name) {
    return Result.success(employeeService.findEmployeePage(pageNo, pageSize, name));
  }

  @ApiOperation("更新员工")
  @PutMapping
  public Result<Boolean> updateEmployee(@RequestBody Employee employee) {
    return Result.success(employeeService.updateEmployee(employee));
  }

  @ApiOperation(value = "根据ID查询员工", response = Result.class)
  @ApiResponses(
      @ApiResponse(
          code = 200, message = "success",
          response = Employee.class)
  )
  @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
  public Result<Employee> findById(@PathVariable Long id) {
    return Result.success(employeeService.findEmployeeById(id));
  }

}

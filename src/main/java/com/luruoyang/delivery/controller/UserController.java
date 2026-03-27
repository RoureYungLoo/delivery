package com.luruoyang.delivery.controller;

import com.luruoyang.delivery.common.Result;
import com.luruoyang.delivery.domain.WxUserLoginDto;
import com.luruoyang.delivery.domain.entity.User;
import com.luruoyang.delivery.service.PhoneService;
import com.luruoyang.delivery.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/**
 * @author luruoyang
 */
@RestController
@RequestMapping("/user")
@Api(tags = "小程序用户管理")
public class UserController {

  @Resource
  private PhoneService phoneService;

  @Resource
  private UserService userService;

  @ApiOperation("发送手机验证码")
  @PostMapping("/sendMsg")
  public Result<Boolean> sendMsg(@RequestBody WxUserLoginDto loginDto) {
    return Result.success(phoneService.sendMsg(loginDto));
  }

  @PostMapping("/login")
  public Result<Boolean> login(@RequestBody WxUserLoginDto loginDto, HttpServletRequest request) {
    return Result.success(userService.login(loginDto, request));
  }

  @PostMapping("/logout")
  public Result logout(HttpServletRequest request) {
    request.getSession().removeAttribute("user");
    return Result.success();
  }
}

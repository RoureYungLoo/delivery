package com.luruoyang.delivery.controller;

import com.luruoyang.delivery.common.Result;
import com.luruoyang.delivery.domain.entity.ShoppingCart;
import com.luruoyang.delivery.service.ShoppingCartService;
import com.sun.org.apache.bcel.internal.generic.RETURN;
import com.sun.org.apache.regexp.internal.RE;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author luruoyang
 */
@RestController
@RequestMapping("/shoppingCart")
@Api(tags = "购物车管理")
public class ShoppingCartController {

  @Resource
  private ShoppingCartService shoppingCartService;

  @ApiOperation("查询购物车")
  @GetMapping("/list")
  public Result findShoppingCartList() {
    return Result.success(shoppingCartService.findAll());
  }

}

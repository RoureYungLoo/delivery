package com.luruoyang.delivery.controller;

import com.luruoyang.delivery.common.Result;
import com.luruoyang.delivery.domain.req.OrderQueryReq;
import com.luruoyang.delivery.domain.vo.PageResponseVo;
import com.luruoyang.delivery.domain.entity.Order;
import com.luruoyang.delivery.service.OrderService;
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
@RequestMapping("/order")
@Api(tags = "订单管理")
public class OrderController {

  @Resource
  private OrderService orderService;

  @GetMapping("/page")
  @ApiOperation("分页查询")
  public Result<PageResponseVo<Order>> page(OrderQueryReq req) {
    PageResponseVo<Order> pageInfo = orderService.page(req);
    return Result.success(pageInfo);
  }
}

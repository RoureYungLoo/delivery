package com.luruoyang.delivery.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.luruoyang.delivery.mapper.OrderMapper;
import com.luruoyang.delivery.service.OrderService;
import com.luruoyang.delivery.domain.vo.PageResponseVo;
import com.luruoyang.delivery.common.Result;
import com.luruoyang.delivery.domain.entity.Order;
import com.luruoyang.delivery.domain.req.OrderQueryReq;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author luruoyang
 */
@Service
public class OrderServiceImpl implements OrderService {
  @Resource
  private OrderMapper orderMapper;

  @Override
  public PageResponseVo<Order> page(OrderQueryReq req) {
    PageHelper.startPage(req.getPage(), req.getPageSize());
    List<Order> orderList = orderMapper.page(req);
    return PageResponseVo.of(PageInfo.of(orderList));
  }
}

package com.luruoyang.delivery.mapper;

import com.luruoyang.delivery.domain.req.OrderQueryReq;
import com.luruoyang.delivery.domain.entity.Order;

import java.util.List;

public interface OrderMapper  {
  List<Order> page(OrderQueryReq req);
}

package com.luruoyang.delivery.service;

import com.luruoyang.delivery.common.Result;
import com.luruoyang.delivery.domain.req.OrderQueryReq;
import com.luruoyang.delivery.domain.vo.PageResponseVo;
import com.luruoyang.delivery.domain.entity.Order;

/**
 * @author luruoyang
 */
public interface OrderService {

  PageResponseVo<Order> page(OrderQueryReq req);
}

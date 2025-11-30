package com.luruoyang.delivery.domain.dto;

import com.luruoyang.delivery.domain.entity.Order;
import com.luruoyang.delivery.domain.entity.OrderDetail;
import lombok.Data;

import java.util.List;

@Data
public class OrderDto extends Order {
    private String userName;
    private String phone;
    private String address;
    private String consignee;
    private List<OrderDetail> orderDetailList;
}

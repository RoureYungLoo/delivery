package com.luruoyang.delivery.mapper;

import com.luruoyang.delivery.domain.entity.ShoppingCart;

import java.util.List;

/**
 * @author luruoyang
 */
public interface ShoppingCartMapper {
  List<ShoppingCart> findAll();
}

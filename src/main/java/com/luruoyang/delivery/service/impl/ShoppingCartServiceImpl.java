package com.luruoyang.delivery.service.impl;

import com.luruoyang.delivery.common.Result;
import com.luruoyang.delivery.domain.entity.ShoppingCart;
import com.luruoyang.delivery.mapper.ShoppingCartMapper;
import com.luruoyang.delivery.service.ShoppingCartService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author luruoyang
 */
@Service
public class ShoppingCartServiceImpl implements ShoppingCartService {
  @Resource
  private ShoppingCartMapper shoppingCartMapper;

  @Override
  public List<ShoppingCart> findAll() {
    return shoppingCartMapper.findAll();
  }

  @Override
  public Boolean add(String shoppingCart) {
    return null;
  }

  @Override
  public Boolean clean() {
    return null;
  }

  @Override
  public Boolean sub(String shoppingCart) {
    return null;
  }
}

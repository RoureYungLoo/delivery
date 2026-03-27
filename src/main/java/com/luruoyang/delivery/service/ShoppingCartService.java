package com.luruoyang.delivery.service;

import com.luruoyang.delivery.common.Result;
import com.luruoyang.delivery.domain.entity.ShoppingCart;

import java.util.List;

/**
 * @author luruoyang
 */
public interface ShoppingCartService {
    List<ShoppingCart> findAll();

    Boolean add(String shoppingCart);

    Boolean clean();

    Boolean sub(String shoppingCart);
}

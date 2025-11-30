package com.luruoyang.delivery.service;

import com.luruoyang.delivery.common.Result;

public interface ShoppingCartService {
    Result findAll();

    Result add(String shoppingCart);

    Result clean();

    Result sub(String shoppingCart);
}

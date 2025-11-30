package com.luruoyang.delivery.service;

import com.luruoyang.delivery.domain.entity.SetmealDish;

import java.util.List;

/**
 * @author luruoyang
 */
public interface SetmealDishService {
  Boolean deleteBySetmealIds(List<Long> setmealIds);

  Boolean saveSetmealDishes(List<SetmealDish> setmealDishes);
}

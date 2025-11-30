package com.luruoyang.delivery.mapper;

import com.luruoyang.delivery.domain.entity.SetmealDish;

import java.util.List;

/**
 * @author luruoyang
 */
public interface SetmealDishMapper {
  List<SetmealDish> findSetmealDishesBySetmealId(Long id);

  int deleteBySetmealId(Long setmealId);

  int saveSetmealDishes(List<SetmealDish> setmealDishes);

  int deleteBySetmealIds(List<Long> setmealIds);
}

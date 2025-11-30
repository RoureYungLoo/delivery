package com.luruoyang.delivery.service.impl;

import com.luruoyang.delivery.common.BaseContext;
import com.luruoyang.delivery.domain.entity.SetmealDish;
import com.luruoyang.delivery.mapper.SetmealDishMapper;
import com.luruoyang.delivery.service.SetmealDishService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author luruoyang
 */
@Service
public class SetmealDishServiceImpl implements SetmealDishService {

  @Resource
  private SetmealDishMapper setmealDishMapper;

  @Override
  public Boolean deleteBySetmealIds(List<Long> setmealIds) {
    return setmealDishMapper.deleteBySetmealIds(setmealIds) == setmealIds.size();
  }

  @Override
  public Boolean saveSetmealDishes(List<SetmealDish> setmealDishes) {
    return setmealDishMapper.saveSetmealDishes(setmealDishes) == setmealDishes.size();
  }
}

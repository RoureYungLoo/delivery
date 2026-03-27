package com.luruoyang.delivery.mapper;

import com.luruoyang.delivery.domain.dto.DishDto;
import com.luruoyang.delivery.domain.entity.Dish;

import java.util.List;

/**
 * @author luruoyang
 */
public interface DishMapper {
  int updateDishStatus(Integer status, List<Long> ids);

  List<Dish> findDishPage(String name);

  int deleteDishByIds(List<Long> ids);

  int updateDishById(DishDto dishDto);

  int saveDish(DishDto dishDto);

  Dish findDishById(Long id);

  int updateDishStatusBatch(List<Dish> dishList);

  List<Dish> findDishByEntity(Dish dish);

  long findDishCountByCategoryId(Long id);
}

package com.luruoyang.delivery.service;

import com.luruoyang.delivery.common.Result;
import com.luruoyang.delivery.domain.dto.DishDto;
import com.luruoyang.delivery.domain.entity.Dish;
import com.luruoyang.delivery.domain.vo.DishVO;
import com.luruoyang.delivery.domain.vo.PageResponseVo;

import java.util.List;

/**
 * @author luruoyang
 */
public interface DishService {
  Boolean updateDishStatus(Integer status, List<Long> ids);

  PageResponseVo<DishVO> findDishPage(Integer pageNo, Integer pageSize, String name);

  Boolean deleteDishByIds(List<Long> ids);

  Boolean updateDishById(DishDto dishDto);

  Boolean saveDish(DishDto dishDto);

  Dish findDishById(Long id);

  List<Dish> findDishList(Dish dish);
}

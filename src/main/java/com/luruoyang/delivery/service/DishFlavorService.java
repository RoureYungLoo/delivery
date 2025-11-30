package com.luruoyang.delivery.service;

import com.luruoyang.delivery.domain.entity.DishFlavor;

import java.util.List;

/**
 * @author luruoyang
 */
public interface DishFlavorService {
  List<DishFlavor> findDishFlavorByDishId(Long id);
}

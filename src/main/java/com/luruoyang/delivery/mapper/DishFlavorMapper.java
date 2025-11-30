package com.luruoyang.delivery.mapper;


import com.luruoyang.delivery.domain.entity.DishFlavor;

import java.util.List;

public interface DishFlavorMapper {
  List<DishFlavor> findDishFlavorByDishId(Long id);
}

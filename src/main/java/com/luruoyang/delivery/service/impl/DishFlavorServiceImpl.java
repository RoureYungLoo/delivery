package com.luruoyang.delivery.service.impl;

import com.luruoyang.delivery.domain.entity.DishFlavor;
import com.luruoyang.delivery.mapper.DishFlavorMapper;
import com.luruoyang.delivery.service.DishFlavorService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author luruoyang
 */
@Service
public class DishFlavorServiceImpl implements DishFlavorService {
  @Resource
  private DishFlavorMapper dishFlavorMapper;

  @Override
  public List<DishFlavor> findDishFlavorByDishId(Long id) {
    return dishFlavorMapper.findDishFlavorByDishId(id);
  }
}

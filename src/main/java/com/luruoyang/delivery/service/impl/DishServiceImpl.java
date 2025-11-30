package com.luruoyang.delivery.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.luruoyang.delivery.common.BaseContext;
import com.luruoyang.delivery.domain.entity.Category;
import com.luruoyang.delivery.domain.vo.DishVO;
import com.luruoyang.delivery.domain.vo.PageResponseVo;
import com.luruoyang.delivery.mapper.CategoryMapper;
import com.luruoyang.delivery.mapper.DishMapper;
import com.luruoyang.delivery.service.CategoryService;
import com.luruoyang.delivery.service.DishFlavorService;
import com.luruoyang.delivery.service.DishService;
import com.luruoyang.delivery.domain.dto.DishDto;
import com.luruoyang.delivery.domain.entity.Dish;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toMap;


/**
 * @author luruoyang
 */
@Service
public class DishServiceImpl implements DishService {
  @Resource
  private DishMapper dishMapper;

  @Resource
  private CategoryService categoryService;

  @Resource
  private DishFlavorService dishFlavorService;

  @Override
  public Boolean updateDishStatus(Integer status, List<Long> ids) {
    List<Dish> dishList = ids.stream().map(id -> Dish.builder()
        .id(id)
        .status(status).
        build()).collect(Collectors.toList());
    return dishMapper.updateDishStatusBatch(dishList) == ids.size();
  }

  @Override
  public PageResponseVo<DishVO> findDishPage(Integer pageNo, Integer pageSize, String name) {
    PageHelper.startPage(pageNo, pageSize);
    List<Dish> dishList = dishMapper.findDishPage(name);
    PageInfo<Dish> pageInfo = new PageInfo<>(dishList);
    List<Long> categoryIdList = dishList.stream().map(Dish::getCategoryId).collect(Collectors.toList());
    List<Category> categoryList = categoryService.findCategoryByIds(categoryIdList);
    Map<Long, Category> categoryMap = categoryList.stream()
        .collect(Collectors.toMap(Category::getId, Function.identity()));
    List<DishVO> dishVos = BeanUtil.copyToList(dishList, DishVO.class);
    dishVos.forEach(dish -> dish.setCategoryName(categoryMap.get(dish.getCategoryId()).getName()));
    PageInfo<DishVO> voPageInfo = PageInfo.of(dishVos);
    voPageInfo.setTotal(pageInfo.getTotal());
    return PageResponseVo.of(voPageInfo);
  }

  @Override
  public Boolean deleteDishByIds(List<Long> ids) {
    return dishMapper.deleteDishByIds(ids) == ids.size();
  }

  @Override
  public Boolean updateDishById(DishDto dishDto) {
    return dishMapper.updateDishById(dishDto) == 1;
  }

  @Override
  public Boolean saveDish(DishDto dishDto) {
    dishDto.setSort(0);
    dishDto.setCreateTime(LocalDateTime.now());
    dishDto.setCreateUser(BaseContext.getTl().toString());
    dishDto.setUpdateTime(LocalDateTime.now());
    dishDto.setUpdateUser(BaseContext.getTl().toString());
    return dishMapper.saveDish(dishDto) == 1;
  }

  @Override
  public Dish findDishById(Long id) {
    Dish dish = dishMapper.findDishById(id);
    DishVO dishVO = BeanUtil.copyProperties(dish, DishVO.class);
    dishVO.setCategoryName(categoryService.findCategoryById(dishVO.getCategoryId()).getName());
    dishVO.setFlavors(dishFlavorService.findDishFlavorByDishId(dishVO.getId()));
    return dishVO;
  }

  @Override
  public List<Dish> findDishList(Dish dish) {
    return dishMapper.findDishByEntity(dish);
  }
}

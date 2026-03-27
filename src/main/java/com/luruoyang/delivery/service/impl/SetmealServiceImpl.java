package com.luruoyang.delivery.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.luruoyang.delivery.common.BaseContext;
import com.luruoyang.delivery.domain.dto.SetmealDto;
import com.luruoyang.delivery.domain.vo.PageResponseVo;
import com.luruoyang.delivery.mapper.SetmealDishMapper;
import com.luruoyang.delivery.service.SetmealDishService;
import com.luruoyang.delivery.service.SetmealService;
import com.luruoyang.delivery.domain.entity.Setmeal;
import com.luruoyang.delivery.domain.entity.SetmealDish;
import com.luruoyang.delivery.mapper.SetmealMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * @author luruoyang
 */
@Service
public class SetmealServiceImpl implements SetmealService {
  @Resource
  private SetmealMapper setmealMapper;

  @Resource
  private SetmealDishMapper setmealDishMapper;

  @Resource
  private SetmealDishService setmealDishService;

  @Override
  public Setmeal findSetmeal(Integer page, Integer pageSize, String name) {
    return null;
  }

  @Override
  public Boolean saveSetmealWithDish() {
    return null;
  }

  @Override
  public Setmeal findSetmealById(Long id) {
    Setmeal setmeal = setmealMapper.querySetmealById(id);
    List<SetmealDish> setmealDishes = setmealDishMapper.findSetmealDishesBySetmealId(id);
    setmeal.setSetmealDishes(setmealDishes);
    return setmeal;
  }

  @Override
  public Boolean updateSetmealWithDish(Long id) {
    return null;
  }

  @Override
  public Boolean removeByIdsWithDish(Long[] ids) {
    setmealDishService.deleteBySetmealIds(Arrays.asList(ids));
    return setmealMapper.deleteByIds(ids) == ids.length;
  }

  @Override
  public List<Setmeal> findSetmealByCategoryId(Setmeal setmeal) {
    return null;
  }

  @Override
  public Boolean updateSetmealStatus(Integer status, List<Long> ids) {
    return setmealMapper.updateSetmealStatus(status, ids) == ids.size();
  }


  @Override
  public Boolean updateSetmeal(Setmeal setmeal) {
    Long setmealId = setmeal.getId();
    List<SetmealDish> setmealDishes = setmeal.getSetmealDishes();
    setmealDishService.deleteBySetmealIds(Collections.singletonList(setmealId));
    setmealDishes.forEach(item -> {
      item.setSetmealId(setmealId);
      item.setIsDeleted(0);
      item.setCreateTime(LocalDateTime.now());
      item.setCreateUser(BaseContext.getTl().toString());
      item.setUpdateTime(LocalDateTime.now());
      item.setUpdateUser(BaseContext.getTl().toString());
    });
    setmealDishService.saveSetmealDishes(setmealDishes);
    return setmealMapper.updateSetmealById(setmeal) == 1;
  }

  @Override
  public PageResponseVo<Setmeal> findSetmealPage(int page, int pageSize) {
    PageHelper.startPage(page, pageSize);
    List<Setmeal> setmealList = setmealMapper.findAll(null);
    PageInfo<Setmeal> pageInfo = PageInfo.of(setmealList);
    return PageResponseVo.of(pageInfo);
  }

  @Override
  public Boolean saveSetmeal(Setmeal setmeal) {
    setmeal.setIsDeleted(0);
    setmeal.setCreateTime(LocalDateTime.now());
    setmeal.setUpdateTime(LocalDateTime.now());
    setmeal.setCreateUser(BaseContext.getTl().toString());
    setmeal.setUpdateUser(BaseContext.getTl().toString());
    setmealMapper.save(setmeal);
    Long setmealId = setmeal.getId();
    List<SetmealDish> setmealDishes = setmeal.getSetmealDishes();
    setmealDishes.forEach(item -> {
      item.setSetmealId(setmealId);
      item.setIsDeleted(0);
      item.setCreateTime(LocalDateTime.now());
      item.setCreateUser(BaseContext.getTl().toString());
      item.setUpdateTime(LocalDateTime.now());
      item.setUpdateUser(BaseContext.getTl().toString());
    });
    setmealDishService.saveSetmealDishes(setmealDishes);
    return true;
  }

  @Override
  public List<Setmeal> findSetmealList(Setmeal setmeal) {
    return setmealMapper.findAll(setmeal);
  }
}

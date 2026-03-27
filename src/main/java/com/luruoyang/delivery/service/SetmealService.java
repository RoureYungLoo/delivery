package com.luruoyang.delivery.service;

import com.github.pagehelper.Page;
import com.luruoyang.delivery.common.Result;
import com.luruoyang.delivery.domain.dto.SetmealDto;
import com.luruoyang.delivery.domain.entity.Setmeal;
import com.luruoyang.delivery.domain.vo.PageResponseVo;

import java.util.List;

public interface SetmealService {
  Setmeal findSetmeal(Integer page, Integer pageSize, String name);

  Boolean saveSetmealWithDish();

  Setmeal findSetmealById(Long id);

  Boolean updateSetmealWithDish(Long id);

  Boolean removeByIdsWithDish(Long[] ids);

  List<Setmeal> findSetmealByCategoryId(Setmeal setmeal);

  Boolean updateSetmealStatus(Integer status, List<Long> ids);

  Boolean updateSetmeal(Setmeal setmeal);

  PageResponseVo<Setmeal> findSetmealPage(int page, int pageSize);

  Boolean saveSetmeal(Setmeal setmeal);

  List<Setmeal> findSetmealList(Setmeal setmeal);
}

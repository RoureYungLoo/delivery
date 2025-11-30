package com.luruoyang.delivery.mapper;

import com.luruoyang.delivery.domain.entity.Setmeal;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author luruoyang
 */
public interface SetmealMapper {
  List<Setmeal> findAll(Setmeal setmeal);

  Setmeal querySetmealById(Long id);

  int updateSetmealById(Setmeal setmeal);

  int updateSetmealStatus(@Param("status") Integer status, @Param("ids") List<Long> ids);

  int deleteByIds(Long[] ids);

  Boolean save(Setmeal setmeal);
}

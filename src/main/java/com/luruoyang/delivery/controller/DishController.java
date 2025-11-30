package com.luruoyang.delivery.controller;

import cn.hutool.core.convert.Convert;
import com.luruoyang.delivery.common.Result;
import com.luruoyang.delivery.domain.dto.DishDto;
import com.luruoyang.delivery.domain.entity.Dish;
import com.luruoyang.delivery.domain.vo.DishVO;
import com.luruoyang.delivery.domain.vo.PageResponseVo;
import com.luruoyang.delivery.service.DishService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author luruoyang
 */
@RestController
@RequestMapping("/dish")
@Api(tags = "菜品管理")
public class DishController {
  @Autowired
  private DishService dishService;

  @GetMapping("/page")
  @ApiOperation("分页查询")
  public Result<PageResponseVo<DishVO>> findDishPage(Integer pageNo, Integer pageSize, String name) {
    return Result.success(dishService.findDishPage(pageNo, pageSize, name));
  }

  @ApiOperation("批量删除")
  @DeleteMapping
  public Result<Boolean> deleteDishByIds(String ids) {
    return Result.success(dishService.deleteDishByIds(Convert.toList(Long.class, ids)));
  }

  @ApiOperation("根据ID更新")
  @PutMapping
  public Result<Boolean> updateDishById(@RequestBody DishDto dishDto) {
    return Result.success(dishService.updateDishById(dishDto));
  }

  @ApiOperation("保存")
  @PostMapping
  public Result<Boolean> saveDish(@RequestBody DishDto dishDto) {
    return Result.success(dishService.saveDish(dishDto));
  }

  @ApiOperation("根据ID查询")
  @GetMapping("/{id}")
  public Result<Dish> findDishById(@PathVariable Long id) {
    return Result.success(dishService.findDishById(id));
  }

  @ApiOperation("查询分类下的所有菜品")
  @GetMapping("/list")
  public Result<List<Dish>> findDishList(Dish dish) {
    return Result.success(dishService.findDishList(dish));
  }

  @ApiOperation("更新订单状态")
  @PostMapping("/status/{status}")
  public Result<Boolean> updateDishStatus(@PathVariable Integer status, String ids) {
    return Result.success(dishService.updateDishStatus(status, Convert.toList(Long.class, ids)));
  }

}

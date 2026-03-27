package com.luruoyang.delivery.controller;

import cn.hutool.core.convert.Convert;
import com.luruoyang.delivery.common.Result;
import com.luruoyang.delivery.domain.dto.SetmealDto;
import com.luruoyang.delivery.domain.entity.Setmeal;
import com.luruoyang.delivery.domain.vo.PageResponseVo;
import com.luruoyang.delivery.service.SetmealService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author luruoyang
 */
@RestController
@RequestMapping("/setmeal")
@Api(tags = "套餐管理")
public class SetmealController {

  @Resource
  private SetmealService setmealService;

  @GetMapping("/page")
  @ApiOperation("条件分页查询")
  public Result<PageResponseVo<Setmeal>> page(int page, int pageSize) {
    return Result.success(setmealService.findSetmealPage(page, pageSize));
  }

  @GetMapping("/{setmealId}")
  @ApiOperation("根据ID单查")
  public Result<Setmeal> queryBySetmealId(@PathVariable("setmealId") Long setmealId) {
    Setmeal setmeal = setmealService.findSetmealById(setmealId);
    return Result.success(setmeal);
  }

  @PutMapping
  @ApiOperation("更新套餐")
  public Result<Boolean> updateSetmeal(@RequestBody Setmeal setmeal) {
    return Result.success(setmealService.updateSetmeal(setmeal));
  }

  @PostMapping("/status/{status}")
  @ApiOperation("起售/停售")
  public Result<Boolean> updateSetmealStatus(@PathVariable("status") Integer status, String ids) {
    return Result.success(setmealService.updateSetmealStatus(status, Convert.toList(Long.class, ids)));
  }

  @DeleteMapping
  @ApiOperation("批量删除")
  public Result<Boolean> deleteByIds(String ids) {
    return Result.success(setmealService.removeByIdsWithDish(Convert.toLongArray(ids)));
  }

  @PostMapping
  @ApiOperation("保存套餐")
  public Result<Boolean> saveSetmeal(@RequestBody Setmeal setmeal) {
    return Result.success(setmealService.saveSetmeal(setmeal));
  }

  @ApiOperation("查询套餐list")
  @GetMapping("/list")
  public Result<List<Setmeal>> findSetmealList(Setmeal setmeal) {
    return Result.success(setmealService.findSetmealList(setmeal));
  }
}

package com.luruoyang.delivery.controller;

import com.luruoyang.delivery.common.Result;
import com.luruoyang.delivery.domain.entity.Category;
import com.luruoyang.delivery.domain.vo.PageResponseVo;
import com.luruoyang.delivery.service.CategoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author luruoyang
 */
@RestController
@RequestMapping("/category")
@Api(tags = "分类管理")
public class CategoryController {

  @Resource
  private CategoryService categoryService;

  @ApiOperation("添加分类")
  @PostMapping
  public Result<Boolean> addCategory(@RequestBody Category category) {
    return Result.success(categoryService.addCategory(category));
  }

  @ApiOperation("根据ID查询分类")
  @GetMapping("/{id}")
  public Result<Category> getCateById(@PathVariable("id") Long id) {
    return Result.success(categoryService.findCategoryById(id));
  }

  @ApiOperation("分页查询")
  @GetMapping("/page")
  public Result<PageResponseVo<Category>> getCatePage(Integer pageNo, Integer pageSize) {
    return Result.success(categoryService.findCategoryPage(pageNo, pageSize));
  }


  @ApiOperation("修改分类")
  @PutMapping
  public Result<Boolean> updateCateById(@RequestBody Category category) {
    return Result.success(categoryService.updateCategoryById(category));
  }

  @ApiOperation("删除分类")
  @DeleteMapping
  public Result<Boolean> deleteCateById(Long id) {
    return Result.success(categoryService.removeCategoryById(id));
  }

  @ApiOperation("根据type查询分类")
  @GetMapping("/list")
  public Result<List<Category>> getCateListByType(Integer type) {
    return Result.success(categoryService.findCategoryListByType(type));
  }
}

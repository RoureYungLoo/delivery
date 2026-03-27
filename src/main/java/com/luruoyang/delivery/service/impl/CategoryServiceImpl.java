package com.luruoyang.delivery.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.luruoyang.delivery.common.BaseContext;
import com.luruoyang.delivery.common.Result;
import com.luruoyang.delivery.domain.vo.PageResponseVo;
import com.luruoyang.delivery.domain.entity.Category;
import com.luruoyang.delivery.enums.BusinessEnum;
import com.luruoyang.delivery.enums.CateErrEnum;
import com.luruoyang.delivery.exception.BusinessException;
import com.luruoyang.delivery.exception.CateException;
import com.luruoyang.delivery.mapper.CategoryMapper;
import com.luruoyang.delivery.mapper.DishMapper;
import com.luruoyang.delivery.service.CategoryService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author lenovo
 */
@Service
public class CategoryServiceImpl implements CategoryService {

  @Resource
  private CategoryMapper categoryMapper;

  @Resource
  private DishMapper dishMapper;

  @Override
  public Boolean addCategory(Category category) {
    category.setCreateTime(LocalDateTime.now());
    category.setCreateUser(BaseContext.getTl().toString());
    category.setUpdateTime(LocalDateTime.now());
    category.setUpdateUser(BaseContext.getTl().toString());
    int saved = categoryMapper.saveCategory(category);
    return saved == 1;
  }

  @Override
  public PageResponseVo<Category> findCategoryPage(Integer pageNo, Integer pageSize) {
    PageHelper.startPage(pageNo, pageSize);
    List<Category> categoryList = categoryMapper.findAll(null);
    return PageResponseVo.of(PageInfo.of(categoryList));
  }

  @Override
  public Boolean updateCategoryById(Category category) {
    Long categoryId = category.getId();
    Category byId = categoryMapper.findById(categoryId);
    if (categoryId == null || byId == null) {
      throw new BusinessException(BusinessEnum.DATA_NOT_EXISTS);
    }
    category.setUpdateTime(LocalDateTime.now());
    category.setUpdateUser(BaseContext.getTl().toString());
    int updated = categoryMapper.updateById(category);
    return updated == 1;
  }

  @Override
  public Boolean removeCategoryById(Long id) {
    long count = dishMapper.findDishCountByCategoryId(id);
    if (count != 0) {
      throw new CateException(CateErrEnum.DISH_ASSOCIATED);
    }
    int deleted = categoryMapper.deleteById(id);
    return deleted == 1;
  }

  @Override
  public List<Category> findCategoryListByType(Integer type) {
    Category category = Category.builder().type(type).build();
    List<Category> categoryList = categoryMapper.findAll(category);
    return categoryList;
  }

  @Override
  public Category findCategoryById(Long id) {
    Category category = categoryMapper.findById(id);
    return category;
  }

  @Override
  public List<Category> findCategoryByIds(List<Long> categoryIdList) {
    return categoryMapper.findByIds(categoryIdList);
  }
}

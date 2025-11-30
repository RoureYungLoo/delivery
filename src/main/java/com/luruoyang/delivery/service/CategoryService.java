package com.luruoyang.delivery.service;

import com.luruoyang.delivery.common.Result;
import com.luruoyang.delivery.domain.entity.Category;
import com.luruoyang.delivery.domain.vo.PageResponseVo;

import java.util.List;

/**
 * @author luruoyang
 */
public interface CategoryService {
  Boolean addCategory(Category category);

  PageResponseVo<Category> findCategoryPage(Integer pageNo, Integer pageSize);

  Boolean updateCategoryById(Category category);

  Boolean removeCategoryById(Long id);

  List<Category> findCategoryListByType(Integer type);

  Category findCategoryById(Long id);

  List<Category> findCategoryByIds(List<Long> categoryIdList);
}

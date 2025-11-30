package com.luruoyang.delivery.mapper;

import com.luruoyang.delivery.domain.entity.Category;

import java.util.List;

/**
 * @author luruoyang
 */
public interface CategoryMapper {
  int saveCategoryList(List<Category> categoryList);

  int saveCategory(Category category);

  int deleteByIds(List<Long> ids);

  int deleteById(Long id);

  int updateById(Category category);

  List<Category> findByIds(List<Long> ids);

  Category findById(Long id);

  List<Category> findAll(Category category);
}

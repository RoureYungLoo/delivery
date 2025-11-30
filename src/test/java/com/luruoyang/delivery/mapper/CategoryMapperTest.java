package com.luruoyang.delivery.mapper;

import com.luruoyang.delivery.domain.entity.Category;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author luruoyang
 */
@SpringBootTest
@Transactional
public class CategoryMapperTest {

  @Resource
  private CategoryMapper categoryMapper;

  private static List<Category> categories;

  @BeforeAll
  public static void before() {
    categories = new ArrayList<>();
    for (int i = 0; i < 3; i++) {
      Category category = Category.builder()
          .type(100 + i)
          .name("typeName" + i)
          .sort(200 + i)
          .build();
      categories.add(category);
    }
  }

  @Test
  @DisplayName("Test saving a single category")
  public void saveCategory() {
    Category category = categories.get(0);
    categoryMapper.saveCategory(category);
    assertNotNull(category.getId(), "Category ID should not be null after saving");
  }

  @Test
  @DisplayName("Test saving multiple categories")
  public void saveCategoryList() {
    List<Category> categoryList = categories.subList(1, 3);
    categoryMapper.saveCategoryList(categoryList);

    for (Category category : categoryList) {
      assertNotNull(category.getId(), "Category ID should not be null after saving");
    }
  }

  @Test
  @DisplayName("Test updating category by ID")
  public void updateById() {
    // First save a category
    Category category = categories.get(0);
    categoryMapper.saveCategory(category);

    // Update the category
    String newName = "newTypeName";
    Integer newType = 666;
    Integer newSort = 999;
    Long newUpdateUser = 1234L;

    category.setName(newName);
    category.setType(newType);
    category.setSort(newSort);

    categoryMapper.updateById(category);

    // Verify the update by retrieving the category
    Category updatedCategory = categoryMapper.findById(category.getId());
    assertEquals(newName, updatedCategory.getName());
    assertEquals(newType, updatedCategory.getType());
    assertEquals(newSort, updatedCategory.getSort());
  }

  @Test
  @DisplayName("Test finding category by ID")
  public void findById() {
    Category category = categories.get(0);
    categoryMapper.saveCategory(category);

    Category foundCategory = categoryMapper.findById(category.getId());
    assertNotNull(foundCategory);
    assertEquals(category.getId(), foundCategory.getId());
    assertEquals(category.getName(), foundCategory.getName());
    assertEquals(category.getType(), foundCategory.getType());
  }

  @Test
  @DisplayName("Test finding multiple categories by IDs")
  public void findByIds() {
    // Save all categories first
    categoryMapper.saveCategoryList(categories);

    List<Long> ids = categories.stream().map(Category::getId).collect(Collectors.toList());
    List<Category> foundCategories = categoryMapper.findByIds(ids);

    assertNotNull(foundCategories);
    assertEquals(categories.size(), foundCategories.size());
    assertTrue(foundCategories.stream().allMatch(c -> ids.contains(c.getId())));
  }

  @Test
  @DisplayName("Test deleting category by ID")
  public void deleteById() {
    Category category = categories.get(0);
    categoryMapper.saveCategory(category);

    Long id = category.getId();
    categoryMapper.deleteById(id);

    Category deletedCategory = categoryMapper.findById(id);
    assertNull(deletedCategory, "Category should be null after deletion");
  }

  @Test
  @DisplayName("Test deleting multiple categories by IDs")
  public void deleteByIds() {
    // Save the categories first
    List<Category> categoryList = categories.subList(1, 3);
    categoryMapper.saveCategoryList(categoryList);

    List<Long> ids = categoryList.stream().map(Category::getId).collect(Collectors.toList());
    categoryMapper.deleteByIds(ids);

    List<Category> deletedCategories = categoryMapper.findByIds(ids);
    assertTrue(deletedCategories.isEmpty(), "Deleted categories list should be empty");
  }
}
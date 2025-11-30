package com.luruoyang.delivery.service;

import cn.hutool.json.JSONUtil;
import com.alibaba.druid.support.json.JSONUtils;
import com.luruoyang.delivery.common.Result;
import com.luruoyang.delivery.domain.entity.Category;
import com.luruoyang.delivery.domain.vo.PageResponseVo;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

/**
 * @author luruoyang
 */
@SpringBootTest
@Slf4j
public class CategoryServiceTest {

  @Resource
  private CategoryService categoryService;

  @Test
  public void findCategoryPage() {

    Result<PageResponseVo<Category>> success = Result.success(categoryService.findCategoryPage(1, 5));
    log.info("success: {}", JSONUtil.toJsonStr(success));
  }
}

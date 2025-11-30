package com.luruoyang.delivery.domain.vo;

import com.github.pagehelper.PageInfo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author luruoyang
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageResponseVo<T> {
  private long total;
  private List<T> list;

  private PageResponseVo(PageInfo<T> pageInfo) {
    total = pageInfo.getTotal();
    list = pageInfo.getList();
  }

  public static <T> PageResponseVo<T> of(PageInfo<T> pageInfo) {
    return new PageResponseVo<>(pageInfo);
  }
}

package com.luruoyang.delivery.domain.vo;

import com.luruoyang.delivery.domain.entity.Dish;
import com.luruoyang.delivery.domain.entity.DishFlavor;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.util.List;

/**
 * @author luruoyang
 */
@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "Dish页面视图对象")
public class DishVO extends Dish {
  @ApiModelProperty("分类名称")
  private String categoryName;

  @ApiModelProperty("菜品口味数据")
  private List<DishFlavor> flavors;
}

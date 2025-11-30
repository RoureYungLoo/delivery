package com.luruoyang.delivery.domain.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.beans.Transient;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author luruoyang
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "Setmeal", description = "套餐表")
public class Setmeal extends BaseEntity implements Serializable {
  private static final long serialVersionUID = 1L;

  @ApiModelProperty("主键")
  private Long id;

  @ApiModelProperty("菜品分类id")
  private Long categoryId;

  @ApiModelProperty("套餐名称")
  private String name;

  @ApiModelProperty("套餐价格")
  private BigDecimal price;

  @ApiModelProperty("状态 0:停用 1:启用")
  private Integer status;

  @ApiModelProperty("编码")
  private String code;

  @ApiModelProperty("描述信息")
  private String description;

  @ApiModelProperty("图片")
  private String image;

  @ApiModelProperty("是否删除")
  private Integer isDeleted;

  @ApiModelProperty("套餐菜品")
  private transient List<SetmealDish> setmealDishes;

  @ApiModelProperty("套餐名称")
  private transient String categoryName;
}

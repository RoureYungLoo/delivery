package com.luruoyang.delivery.domain.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.io.Serializable;

/**
 * @author luruoyang
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "菜品分类表/套餐分类表")
public class Category extends BaseEntity implements Serializable {
  private static final long serialVersionUID = 1L;

  @ApiModelProperty(value = "主键")
  private Long id;

  @ApiModelProperty(value = "类型   1 菜品分类 2 套餐分类")
  private Integer type;

  @ApiModelProperty(value = "分类名称")
  private String name;

  @ApiModelProperty(value = "顺序", example = "0")
  private Integer sort;

}

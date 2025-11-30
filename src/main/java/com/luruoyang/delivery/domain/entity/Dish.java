package com.luruoyang.delivery.domain.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author luruoyang
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "Dish", description = "菜品表")
public class Dish extends BaseEntity implements Serializable {
  private static final long serialVersionUID = 1L;

  @ApiModelProperty("主键")
  private Long id;

  @ApiModelProperty("菜品名称")
  private String name;

  @ApiModelProperty("菜品分类id")
  private Long categoryId;

  @ApiModelProperty("菜品价格")
  private BigDecimal price;

  @ApiModelProperty("商品码")
  private String code;

  @ApiModelProperty("图片")
  private String image;

  @ApiModelProperty("描述信息")
  private String description;

  @ApiModelProperty("状态 0 停售 1 起售")
  private Integer status;

  @ApiModelProperty("顺序")
  private Integer sort;

  @ApiModelProperty("是否删除")
  private Integer isDeleted;
}

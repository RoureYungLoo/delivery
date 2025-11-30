package com.luruoyang.delivery.domain.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @author luruoyang
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "DishFlavor", description = "DishFlavor对象")
public class DishFlavor extends BaseEntity implements Serializable {
  private static final long serialVersionUID = 1L;

  @ApiModelProperty("主键")
  private Long id;

  @ApiModelProperty("菜品")
  private Long dishId;

  @ApiModelProperty("口味名称")
  private String name;

  @ApiModelProperty("口味数据list")
  private String value;

  @ApiModelProperty("是否删除")
  private Integer isDeleted;
}

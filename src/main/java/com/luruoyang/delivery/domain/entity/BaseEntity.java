package com.luruoyang.delivery.domain.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @author luruoyang
 */
@ApiModel(description = "实体类通用属性")
@Data
public class BaseEntity implements Serializable {
  private static final long serialVersionUID = 1L;

  @ApiModelProperty("创建时间")
  private LocalDateTime createTime;

  @ApiModelProperty("更新时间")
  private LocalDateTime updateTime;

  @ApiModelProperty("创建人")
  private String createUser;

  @ApiModelProperty("更新人")
  private String updateUser;
}

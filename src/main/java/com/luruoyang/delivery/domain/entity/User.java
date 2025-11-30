package com.luruoyang.delivery.domain.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.io.Serializable;

/**
 * @author luruoyang
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "User", description = "用户表")
public class User extends BaseEntity implements Serializable {
  private static final long serialVersionUID = 1L;

  @ApiModelProperty("主键")
  private Long id;

  @ApiModelProperty("姓名")
  private String name;

  @ApiModelProperty("手机号")
  private String phone;

  @ApiModelProperty("性别")
  private String sex;

  @ApiModelProperty("身份证号")
  private String idNumber;

  @ApiModelProperty("头像")
  private String avatar;

  @ApiModelProperty("状态 0:禁用，1:正常")
  private Integer status;

}

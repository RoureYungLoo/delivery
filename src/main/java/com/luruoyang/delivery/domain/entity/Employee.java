package com.luruoyang.delivery.domain.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @author luruoyang
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "Employee", description = "员工对象")
public class Employee extends BaseEntity implements Serializable {
  private static final long serialVersionUID = 1L;

  @ApiModelProperty(value = "主键",example = "1001")
  private Long id;

  @ApiModelProperty(value = "姓名",example = "lisi")
  private String name;

  @ApiModelProperty(value = "用户名",example = "userlisi")
  private String username;

  @ApiModelProperty("密码")
  private String password;

  @ApiModelProperty("手机号")
  private String phone;

  @ApiModelProperty("性别")
  private String sex;

  @ApiModelProperty("身份证号")
  private String idNumber;

  @ApiModelProperty("状态 0:禁用，1:正常")
  private Integer status;

}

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
@ApiModel(value = "AddressBook", description = "AddressBook 对象")
public class AddressBook extends BaseEntity implements Serializable {
  private static final long serialVersionUID = 1L;

  @ApiModelProperty(value = "主键", example = "100001234")
  private Long id;

  @ApiModelProperty(value = "用户id", example = "lisi")
  private Long userId;

  @ApiModelProperty(value = "收货人", example = "lisi")
  private String consignee;

  @ApiModelProperty(value = "性别 0 女 1 男", example = "1")
  private Integer sex;

  @ApiModelProperty(value = "手机号", example = "18812342345")
  private String phone;

  @ApiModelProperty(value = "省级区划编号", example = "provinceCode")
  private String provinceCode;

  @ApiModelProperty(value = "省级名称", example = "河南省")
  private String provinceName;

  @ApiModelProperty(value = "市级区划编号", example = "cityCode")
  private String cityCode;

  @ApiModelProperty(value = "市级名称", example = "郑州市")
  private String cityName;

  @ApiModelProperty(value = "区级区划编号", example = "")
  private String districtCode;

  @ApiModelProperty(value = "区级名称", example = "")
  private String districtName;

  @ApiModelProperty(value = "详细地址", example = "")
  private String detail;

  @ApiModelProperty(value = "标签", example = "")
  private String label;

  @ApiModelProperty(value = "默认 0 否 1是", example = "")
  private Integer isDefault;

  @ApiModelProperty(value = "是否删除", example = "0")
  private Integer isDeleted;
}

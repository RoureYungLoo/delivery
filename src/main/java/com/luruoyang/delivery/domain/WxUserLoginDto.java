package com.luruoyang.delivery.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author luruoyang
 */
@Data
@ApiModel(description = "WxUserLoginDto对象")
public class WxUserLoginDto {
  @ApiModelProperty(value = "验证码", example = "1234")
  private String code;
  @ApiModelProperty(value = "手机号码", example = "18812345678")
  private String phone;
}

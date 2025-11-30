package com.luruoyang.delivery.enums;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * @author luruoyang
 */
@Getter
public enum StatusEnum {
  ENABLED(1, "启用"),

  DISABLED(0, "禁用");

  private final Integer code;
  private final String desc;

  StatusEnum(int code, String desc) {
    this.code = code;
    this.desc = desc;
  }
}

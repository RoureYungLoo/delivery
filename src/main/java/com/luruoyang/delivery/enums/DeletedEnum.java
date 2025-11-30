package com.luruoyang.delivery.enums;

import lombok.Getter;

/**
 * @author luruoyang
 */
@Getter
public enum DeletedEnum {

  DELETED(1, "已删除"),

  UNDELETED(0, "未删除");

  private final Integer code;
  private final String desc;

  DeletedEnum(Integer code, String desc) {
    this.code = code;
    this.desc = desc;
  }
}

package com.luruoyang.delivery.enums;

public enum BusinessEnum {
  INVALID_ACCOUNT("无效的账户!"),
  DATA_NOT_EXISTS("数据不存在");

  BusinessEnum(String value) {
    this.value = value;
  }

  private String value;

  public String getValue() {
    return value;
  }
}

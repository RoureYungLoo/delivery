package com.luruoyang.delivery.common;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

/**
 * @author luruoyang
 */
@Data
public class Result<T> {
  private Integer code;
  private String msg;
  private T data;

  private Map<String, Object> map = new HashMap<>();

  public static <T> Result<T> success(T data) {
    Result<T> tmp = new Result<>();
    tmp.data = data;
    tmp.code = 200;
    tmp.msg = "success";
    return tmp;
  }

  public static <T> Result<T> success() {
    Result<T> result = new Result<>();
    result.msg = "success";
    result.code = 200;
    result.data = null;
    return result;
  }

  public static <T> Result<T> error(String msg) {
    Result<T> tmp = new Result<>();
    tmp.code = 500;
    tmp.msg = msg;
    return tmp;
  }

  public Result<T> add(String key, Object value) {
    this.map.put(key, value);
    return this;
  }

}

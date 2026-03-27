package com.luruoyang.delivery.service;

import com.luruoyang.delivery.domain.WxUserLoginDto;

import javax.servlet.http.HttpServletRequest;

/**
 * @author luruoyang
 */
public interface UserService {
  boolean login(WxUserLoginDto phone, HttpServletRequest request);
}

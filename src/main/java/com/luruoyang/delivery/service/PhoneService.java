package com.luruoyang.delivery.service;

import com.luruoyang.delivery.domain.WxUserLoginDto;
import com.luruoyang.delivery.domain.entity.User;

/**
 * @author luruoyang
 */
public interface PhoneService {
  boolean sendMsg(WxUserLoginDto loginDto);
}

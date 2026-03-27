package com.luruoyang.delivery.mapper;

import com.luruoyang.delivery.domain.entity.User;

/**
 * @author luruoyang
 */
public interface UserMapper {
  User findByPhone(String phone);

  int saveUser(User user);
}

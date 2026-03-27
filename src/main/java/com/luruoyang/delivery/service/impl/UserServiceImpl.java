package com.luruoyang.delivery.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.luruoyang.delivery.common.Constants;
import com.luruoyang.delivery.domain.WxUserLoginDto;
import com.luruoyang.delivery.domain.entity.User;
import com.luruoyang.delivery.enums.StatusEnum;
import com.luruoyang.delivery.mapper.UserMapper;
import com.luruoyang.delivery.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.util.Random;

/**
 * @author luruoyang
 */
@Service
@Slf4j
public class UserServiceImpl implements UserService {
  @Resource
  private StringRedisTemplate stringRedisTemplate;

  @Resource
  private UserMapper userMapper;

  @Override
  public boolean login(WxUserLoginDto loginDto, HttpServletRequest request) {
    boolean res = false;
    String phone = loginDto.getPhone();
    String key = String.format("%s::%s", Constants.PHONE_VERIFY_CODE, phone);
    String code = stringRedisTemplate.opsForValue().get(key);
    if (StrUtil.isBlank(code)) {
      throw new RuntimeException("系统异常");
    }

    res = code.equals(loginDto.getCode());
    stringRedisTemplate.delete(key);

    User user = userMapper.findByPhone(phone);
    if (ObjectUtils.isEmpty(user)) {
      user = new User();
      User registerUser = new User();
      registerUser.setId(new Random().nextLong());
      registerUser.setPhone(phone);
      registerUser.setStatus(StatusEnum.ENABLED.getCode());
      userMapper.saveUser(registerUser);
      BeanUtil.copyProperties(registerUser, user);
    }

    request.getSession().setAttribute("user", user.getId());

    return res;
  }
}

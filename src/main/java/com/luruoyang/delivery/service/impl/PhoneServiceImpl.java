package com.luruoyang.delivery.service.impl;

import cn.hutool.core.util.RandomUtil;
import com.luruoyang.delivery.common.Constants;
import com.luruoyang.delivery.domain.WxUserLoginDto;
import com.luruoyang.delivery.domain.entity.User;
import com.luruoyang.delivery.service.PhoneService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

/**
 * @author luruoyang
 */
@Service
@Slf4j
public class PhoneServiceImpl implements PhoneService {

  @Resource
  private StringRedisTemplate stringRedisTemplate;

  @Override
  public boolean sendMsg(WxUserLoginDto loginDto) {
    String code = String.valueOf(RandomUtil.randomInt(1000, 10000));
    stringRedisTemplate.opsForValue().set(
        String.format("%s::%s", Constants.PHONE_VERIFY_CODE, loginDto.getPhone()),
        code,
        10,
        TimeUnit.MINUTES);

    log.info("验证码已发送: {}", code);

    return true;
  }
}

package com.luruoyang.delivery.exception;

import com.luruoyang.delivery.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author luruoyang
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

  @ExceptionHandler(RuntimeException.class)
  public Result<String> globalException(RuntimeException ex) {
    log.warn("A global runtime exception occurred: {}", ex.getMessage());
    return Result.error(ex.getMessage());
  }

  @ExceptionHandler(BusinessException.class)
  public Result<String> businessExceptionHandler(BusinessException bex) {
    log.error("A business exception occurred: {}", bex.getMessage());
    return Result.error(bex.getMessage());
  }

  @ExceptionHandler(CateException.class)
  public Result<String> cateExceptionHandler(CateException cex) {
    log.error("A category exception occurred: {}", cex.getMessage());
    return Result.error(cex.getMessage());
  }
}

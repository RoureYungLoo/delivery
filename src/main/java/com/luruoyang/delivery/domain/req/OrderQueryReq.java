package com.luruoyang.delivery.domain.req;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.luruoyang.delivery.domain.entity.Order;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @author luruoyang
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel(description = "OrderQueryReq请求对象")
public class OrderQueryReq extends Order implements Serializable {
  @ApiModelProperty("页码")
  private Integer page;

  @ApiModelProperty("页大小")
  private Integer pageSize;

  @ApiModelProperty("开始时间")
  @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime beginTime;

  @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  @ApiModelProperty("结束时间")
  private LocalDateTime endTime;
}

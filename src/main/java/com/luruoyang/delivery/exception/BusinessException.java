package com.luruoyang.delivery.exception;

import com.luruoyang.delivery.enums.BusinessEnum;

public class BusinessException extends RuntimeException {
    BusinessEnum businessEnum;

    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(BusinessEnum businessEnum) {
        super(businessEnum.getValue());
        this.businessEnum = businessEnum;
    }
}

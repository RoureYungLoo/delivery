package com.luruoyang.delivery.exception;

import com.luruoyang.delivery.enums.CateErrEnum;

public class CateException extends RuntimeException {

    public CateException(String message) {
        super(message);
    }

    public CateException(CateErrEnum cateErrEnum) {
        super(cateErrEnum.getValue());
    }
}

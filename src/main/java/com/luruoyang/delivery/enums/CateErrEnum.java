package com.luruoyang.delivery.enums;

public enum CateErrEnum {
    DISH_ASSOCIATED("dish associated"),
    SETMEAL_ASSOCIATED("setmeal associated"),
    ;

    CateErrEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    private String value;
}

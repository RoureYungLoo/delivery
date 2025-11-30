package com.luruoyang.delivery.common;

public class BaseContext {
    private static ThreadLocal<Long> tl = new ThreadLocal<>();

    public static void setTl(Long userId) {
        tl.set(userId);
    }

    public static Long getTl() {
        return tl.get();
    }
}

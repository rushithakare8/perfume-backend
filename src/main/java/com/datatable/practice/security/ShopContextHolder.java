package com.datatable.practice.security;

import org.springframework.stereotype.Component;

@Component
public class ShopContextHolder {
    private static final ThreadLocal<Long> currentShopId = new ThreadLocal<>();
    private static final ThreadLocal<String> currentShopName = new ThreadLocal<>();

    public static Long getCurrentShopId() {
        return currentShopId.get();
    }

    public static void setCurrentShopId(Long shopId) {
        currentShopId.set(shopId);
    }

    public static String getCurrentShopName() {
        return currentShopName.get();
    }

    public static void setCurrentShopName(String shopName) {
        currentShopName.set(shopName);
    }

    public static void clear() {
        currentShopId.remove();
        currentShopName.remove();
    }
}

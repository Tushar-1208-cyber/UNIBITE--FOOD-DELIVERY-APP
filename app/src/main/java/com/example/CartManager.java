package com.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Holds the in-memory shopping cart items shared across item detail and cart screens.
 */
public final class CartManager {
    private static final List<FoodItem> CART_ITEMS = new ArrayList<>();

    private CartManager() {
    }

    public static List<FoodItem> getItems() {
        return CART_ITEMS;
    }

    public static boolean containsItem(String name) {
        if (name == null) {
            return false;
        }
        for (FoodItem item : CART_ITEMS) {
            if (name.equals(item.getName())) {
                return true;
            }
        }
        return false;
    }

    public static void addItem(FoodItem newItem) {
        if (newItem == null || newItem.getName() == null) {
            return;
        }
        for (FoodItem existing : CART_ITEMS) {
            if (newItem.getName().equals(existing.getName())) {
                existing.setQuantity(existing.getQuantity() + 1);
                return;
            }
        }
        CART_ITEMS.add(newItem);
    }

    public static void removeItemByName(String name) {
        if (name == null) {
            return;
        }
        for (int i = 0; i < CART_ITEMS.size(); i++) {
            if (name.equals(CART_ITEMS.get(i).getName())) {
                CART_ITEMS.remove(i);
                return;
            }
        }
    }

    public static int getSubtotal() {
        int total = 0;
        for (FoodItem item : CART_ITEMS) {
            total += item.getPrice() * item.getQuantity();
        }
        return total;
    }

    public static boolean isEmpty() {
        return CART_ITEMS.isEmpty();
    }

    public static void clear() {
        CART_ITEMS.clear();
    }
}

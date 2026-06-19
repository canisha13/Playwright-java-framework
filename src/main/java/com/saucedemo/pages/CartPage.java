package com.saucedemo.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public final class CartPage {

    private final Locator cartItems;

    public CartPage(Page page) {
        cartItems = page.locator(".inventory_item_name");
    }

    public boolean containsProduct(String productName) {
        return cartItems.allInnerTexts().contains(productName);
    }
}
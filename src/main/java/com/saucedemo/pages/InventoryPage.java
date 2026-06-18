package com.saucedemo.pages;

import com.microsoft.playwright.*;

public final class InventoryPage {

    private final Locator title;
    private final Locator inventoryItems;

    public InventoryPage(Page page) {
        title = page.locator(".title");
        inventoryItems = page.locator(".inventory_item");
    }

    public boolean isLoaded() {
        title.waitFor();
        return "Products".equals(title.innerText());
    }

    public int productCount() {
        return inventoryItems.count();
    }
}
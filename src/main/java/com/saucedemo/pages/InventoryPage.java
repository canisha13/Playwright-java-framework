package com.saucedemo.pages;

import com.microsoft.playwright.*;

public final class InventoryPage {

    private final Page page;
    private final Locator title;
    private final Locator inventoryItems;
    private final Locator cartLink;

    public InventoryPage(Page page) {

        this.page = page;

        title = page.locator(".title");
        inventoryItems = page.locator(".inventory_item");
        cartLink = page.locator(".shopping_cart_link");
    }

    public boolean isLoaded() {
        title.waitFor();
        return "Products".equals(title.innerText());
    }

    public int productCount() {
        return inventoryItems.count();
    }

    public void addProductToCart(String productName) {

        page.locator(".inventory_item")
                .filter(new Locator.FilterOptions()
                        .setHasText(productName))
                .locator("button")
                .click();
    }

    public void openCart() {
        cartLink.click();
    }
}
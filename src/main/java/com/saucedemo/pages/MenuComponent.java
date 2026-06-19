package com.saucedemo.pages;

import com.microsoft.playwright.Page;

public final class MenuComponent {

    private final Page page;

    public MenuComponent(Page page) {
        this.page = page;
    }

    public void logout() {

        page.locator("#react-burger-menu-btn").click();

        page.locator("#logout_sidebar_link").click();
    }
}
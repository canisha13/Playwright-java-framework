package com.saucedemo.tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("SauceDemo")
@Feature("Cart")
public class InventoryTest extends BaseTest {

    @Test(description = "User can add a product to the cart")
    @Story("Add product to cart")
    public void userCanAddProductToCart() {

        loginPage.open(config.baseUrl());

        loginPage.login(
                config.username(),
                config.password()
        );

        inventoryPage.addProductToCart(
                "Sauce Labs Backpack"
        );

        inventoryPage.openCart();

        Assert.assertTrue(
                cartPage.containsProduct(
                        "Sauce Labs Backpack"
                )
        );
    }

    @Test(description = "Negative test to demonstrate failure evidence")
    @Story("Negative cart validation")
    public void wrongProductShouldFail() {

        loginPage.open(config.baseUrl());

        loginPage.login(
                config.username(),
                config.password()
        );

        inventoryPage.addProductToCart(
                "Sauce Labs Backpack"
        );

        inventoryPage.openCart();

        Assert.assertTrue(
                cartPage.containsProduct(
                        "Sauce Labs Bike Light"
                )
        );
    }
}
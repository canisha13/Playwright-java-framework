package com.saucedemo.tests;

import com.saucedemo.listeners.TestListener;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.Listeners;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Listeners(TestListener.class)
@Epic("SauceDemo")
@Feature("Authentication")
public final class LoginTest extends BaseTest {

    @Test(description = "A valid user can log in")
    @Story("Valid login")
    public void validUserCanLogIn() {

        LoginPage loginPage = new LoginPage(manager.page());
        InventoryPage inventoryPage = new InventoryPage(manager.page());

        loginPage.open(config.baseUrl());
        loginPage.login(
                config.username(),
                config.password()
        );

        assertThat(manager.page())
                .hasURL(java.util.regex.Pattern.compile("inventory.html"));

        Assert.assertTrue(inventoryPage.isLoaded());
        Assert.assertTrue(inventoryPage.productCount() > 0);
    }

    @Test(description = "User cannot log in with invalid password")
    @Story("Invalid password")
    public void invalidPasswordCannotLogin() {

        LoginPage loginPage = new LoginPage(manager.page());

        loginPage.open(config.baseUrl());

        loginPage.login(
                config.username(),
                "wrong_password"
        );

        Assert.assertTrue(
                loginPage.errorText()
                        .contains("Username and password do not match")
        );
    }
}
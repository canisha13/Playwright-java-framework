package com.saucedemo.tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("SauceDemo")
@Feature("Logout")
public class LogoutTest extends BaseTest {

    @Test(description = "User can logout successfully")
    @Story("Logout")
    public void userCanLogout() {

        loginPage.open(config.baseUrl());

        loginPage.login(
                config.username(),
                config.password()
        );

        menuComponent.logout();

        Assert.assertTrue(
                manager.page().url().contains("saucedemo.com")
        );
    }
}
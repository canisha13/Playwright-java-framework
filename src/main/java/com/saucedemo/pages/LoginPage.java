package com.saucedemo.pages;
import com.microsoft.playwright.*;
public final class LoginPage {
private final Page page;
private final Locator username;
private final Locator password;
private final Locator loginButton;
private final Locator errorMessage;
public LoginPage(Page page) {
this.page = page;
username = page.locator("#user-name");
password = page.locator("#password");
loginButton = page.locator("#login-button");
errorMessage = page.locator("[data-test='error']");
}
public void open(String baseUrl) { page.navigate(baseUrl); }
public void login(String user, String pass) {
username.fill(user);
password.fill(pass);
loginButton.click();
}
public String errorText() { return errorMessage.innerText(); }
}
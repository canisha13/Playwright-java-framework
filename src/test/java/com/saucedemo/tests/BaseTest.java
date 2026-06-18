package com.saucedemo.tests;

import com.microsoft.playwright.Page;
import com.saucedemo.config.*;
import com.saucedemo.core.PlaywrightManager;
import com.saucedemo.reporting.ExtentReportManager;
import io.qameta.allure.Allure;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.ByteArrayInputStream;

public abstract class BaseTest {

    protected FrameworkConfig config;
    public PlaywrightManager manager;

    @BeforeMethod(alwaysRun = true)
    public void setUp(java.lang.reflect.Method method) {

        config = ConfigLoader.load();

        ExtentReportManager.start(method.getName());

        manager = new PlaywrightManager(config);
        manager.start();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        try {

            if (result.getStatus() == ITestResult.FAILURE
                    && manager != null) {

                Page page = manager.page();

                byte[] screenshot = page.screenshot(
                        new Page.ScreenshotOptions()
                                .setFullPage(true)
                );

                Allure.addAttachment(
                        "Failure Screenshot",
                        "image/png",
                        new ByteArrayInputStream(screenshot),
                        ".png"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        if (manager != null) {
            manager.stop();
        }

        ExtentReportManager.flush();
    }
}
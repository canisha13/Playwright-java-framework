package com.saucedemo.tests;

import com.microsoft.playwright.Page;
import com.saucedemo.config.*;
import com.saucedemo.core.PlaywrightManager;
import com.saucedemo.reporting.ExtentReportManager;
import io.qameta.allure.Allure;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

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

        Path videoPath = null;

        try {

            if (manager != null
                    && manager.page() != null
                    && manager.page().video() != null) {

                videoPath = manager.page().video().path();
            }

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

        try {

            if (result.getStatus() == ITestResult.FAILURE
                    && videoPath != null
                    && Files.exists(videoPath)) {

                try (InputStream in = Files.newInputStream(videoPath)) {

                    Allure.addAttachment(
                            "Failure Video",
                            "video/webm",
                            in,
                            ".webm"
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        ExtentReportManager.flush();
    }
}
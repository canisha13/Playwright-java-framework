package com.saucedemo.tests;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Tracing;
import com.saucedemo.config.*;
import com.saucedemo.core.PlaywrightManager;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.MenuComponent;
import com.saucedemo.reporting.ExtentReportManager;
import com.saucedemo.utils.ArtifactPaths;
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

    protected LoginPage loginPage;
    protected InventoryPage inventoryPage;
    protected CartPage cartPage;
    protected MenuComponent menuComponent;

    @BeforeMethod(alwaysRun = true)
    public void setUp(java.lang.reflect.Method method) {

        config = ConfigLoader.load();

        ExtentReportManager.start(method.getName());

        manager = new PlaywrightManager(config);
        manager.start();

        loginPage = new LoginPage(manager.page());
        inventoryPage = new InventoryPage(manager.page());
        cartPage = new CartPage(manager.page());
        menuComponent = new MenuComponent(manager.page());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        Path videoPath = null;
        Path tracePath = null;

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

         //       System.out.println("########## ATTACHING SCREENSHOT ##########");

                Allure.addAttachment(
                        "Failure Screenshot",
                        "image/png",
                        new ByteArrayInputStream(screenshot),
                        ".png"
                );

                if (config.captureTraceOnFailure()) {

                    tracePath = ArtifactPaths.traces()
                            .resolve(result.getName() + ".zip");

                    manager.context().tracing().stop(
                            new Tracing.StopOptions()
                                    .setPath(tracePath)
                    );
                }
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

            if (result.getStatus() == ITestResult.FAILURE
                    && tracePath != null
                    && Files.exists(tracePath)) {

            //	System.out.println("########## ATTACHING TRACE ##########");

                try (InputStream in = Files.newInputStream(tracePath)) {

                    Allure.addAttachment(
                            "Failure Trace",
                            "application/zip",
                            in,
                            ".zip"
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        ExtentReportManager.flush();
    }
}
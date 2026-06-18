package com.saucedemo.listeners;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Tracing;
import com.saucedemo.reporting.ExtentReportManager;
import com.saucedemo.tests.BaseTest;
import com.saucedemo.utils.ArtifactPaths;
import io.qameta.allure.Allure;
import org.testng.*;

import java.io.*;
import java.nio.file.*;
import java.time.*;

public final class TestListener implements ITestListener {

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentReportManager.current().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        Object instance = result.getInstance();

        if (!(instance instanceof BaseTest test) || test.manager == null) {
            return;
        }

        try {

            String stamp = LocalDateTime.now().toString().replace(':', '-');

            Path screenshot = ArtifactPaths.screenshots()
                    .resolve(result.getName() + "-" + stamp + ".png");

            Page page = test.manager.page();

            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(screenshot)
                    .setFullPage(true));

            ExtentReportManager.current().fail(result.getThrowable());
            ExtentReportManager.current()
                    .addScreenCaptureFromPath(screenshot.toString());

            try (InputStream in = Files.newInputStream(screenshot)) {
                Allure.addAttachment(
                        "Failure screenshot",
                        "image/png",
                        in,
                        ".png");
            }

            Path trace = ArtifactPaths.traces()
                    .resolve(result.getName() + "-" + stamp + ".zip");

            test.manager.context().tracing().stop(
                    new Tracing.StopOptions().setPath(trace));

        } catch (Exception e) {

            ExtentReportManager.current()
                    .warning("Evidence capture failed: " + e.getMessage());
        }
    }
}
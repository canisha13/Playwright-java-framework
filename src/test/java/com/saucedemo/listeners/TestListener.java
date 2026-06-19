package com.saucedemo.listeners;

import com.microsoft.playwright.Page;
import com.saucedemo.reporting.ExtentReportManager;
import com.saucedemo.tests.BaseTest;
import com.saucedemo.utils.ArtifactPaths;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.nio.file.Path;
import java.time.LocalDateTime;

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

            if (page != null) {

                page.screenshot(
                        new Page.ScreenshotOptions()
                                .setPath(screenshot)
                                .setFullPage(true)
                );

                ExtentReportManager.current()
                        .addScreenCaptureFromPath(
                                "../screenshots/" + screenshot.getFileName()
                        );
            }

            ExtentReportManager.current().fail(result.getThrowable());

        } catch (Exception e) {

            e.printStackTrace();

            ExtentReportManager.current()
                    .warning("Evidence capture failed: " + e.getMessage());
        }
    }
}
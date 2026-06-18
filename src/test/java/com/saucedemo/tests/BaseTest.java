package com.saucedemo.tests;

import com.saucedemo.config.*;
import com.saucedemo.core.PlaywrightManager;
import com.saucedemo.reporting.ExtentReportManager;
import org.testng.annotations.*;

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
    public void tearDown() {

        if (manager != null) {
            manager.stop();
        }

        ExtentReportManager.flush();
    }
}
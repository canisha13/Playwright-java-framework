package com.saucedemo.config;

import java.io.InputStream;
import java.util.Properties;

public final class ConfigLoader {

    private ConfigLoader() {
    }

    public static FrameworkConfig load() {

        Properties p = new Properties();

        String environment = System.getProperty("env", "local");

        try (InputStream in = ConfigLoader.class.getClassLoader()
                .getResourceAsStream(environment + ".properties")) {

            if (in == null) {
                throw new IllegalStateException(
                        environment + ".properties not found"
                );
            }

            p.load(in);

        } catch (Exception e) {

            throw new IllegalStateException(
                    "Could not load framework configuration",
                    e
            );
        }

        return new FrameworkConfig(
                value("baseUrl", p),
                value("browser", p),
                Boolean.parseBoolean(value("headless", p)),
                Integer.parseInt(value("slowMoMilliseconds", p)),
                Integer.parseInt(value("actionTimeoutMilliseconds", p)),
                Integer.parseInt(value("navigationTimeoutMilliseconds", p)),
                envOr("SAUCE_USERNAME", value("username", p)),
                envOr("SAUCE_PASSWORD", value("password", p)),
                value("reportType", p),
                Boolean.parseBoolean(value("captureScreenshotOnFailure", p)),
                Boolean.parseBoolean(value("captureTraceOnFailure", p)),
                Boolean.parseBoolean(value("recordVideo", p))
        );
    }

    private static String value(String key, Properties p) {
        return System.getProperty(key, p.getProperty(key));
    }

    private static String envOr(String key, String fallback) {

        String value = System.getenv(key);

        return value == null || value.isBlank()
                ? fallback
                : value;
    }
}
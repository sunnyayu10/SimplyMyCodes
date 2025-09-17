package com.bdd.config;

public enum ConfigProperties {

	BASE_URL("baseUrl"),
    BROWSER("browser"),
    HEADLESS("headless"),
    EXPLICIT_WAIT("explicitWait"),
    PAGELOAD_TIMEOUT("pageLoadTimeout"),
    SCREENSHOT_PATH("screenshotPath");

    private final String key;
    ConfigProperties(String key) { this.key = key; }
    public String key() { return key; }
}

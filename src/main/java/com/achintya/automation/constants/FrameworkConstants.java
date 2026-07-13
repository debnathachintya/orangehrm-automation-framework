package com.achintya.automation.constants;

import java.time.Duration;

public class FrameworkConstants {
    private FrameworkConstants() {

    }

    public static final String CONFIG_FILE_PATH = "src/test/resources/config/config.properties";
    public static final Duration EXPLICIT_WAIT = Duration.ofSeconds(10);
    public static final Duration IMPLICIT_WAIT = Duration.ofSeconds(5);
    public static final Duration PAGE_LOAD_TIMEOUT = Duration.ofSeconds(30);
}

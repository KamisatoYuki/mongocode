package com.example.config;

import io.javalin.config.JavalinConfig;

public class AppConfig {
    public static void configure(JavalinConfig config) {
        RouterConfig.configure(config);
    }
}

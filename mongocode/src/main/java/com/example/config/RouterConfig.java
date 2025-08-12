package com.example.config;

import static io.javalin.apibuilder.ApiBuilder.path;

import com.example.api.CodeApi;

import io.javalin.config.JavalinConfig;

public class RouterConfig {
    public static void configure(JavalinConfig config) {
        config.router.apiBuilder(() -> {
            path("/api", () -> {
                new CodeApi().registerRoutes(config.router);
            });
        });
    }
}

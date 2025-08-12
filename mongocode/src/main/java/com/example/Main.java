package com.example;

import com.example.config.AppConfig;

import io.javalin.Javalin;

public class Main {
    public static void main(String[] args) {
        Javalin.create(AppConfig::configure).start(7070);
    }
}
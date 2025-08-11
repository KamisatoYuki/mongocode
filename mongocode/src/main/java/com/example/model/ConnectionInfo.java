package com.example.model;

import lombok.Data;

@Data
public class ConnectionInfo {
    private String databaseName;
    private String username;
    private String password;
    private String packageName;
    private String projectName;
}

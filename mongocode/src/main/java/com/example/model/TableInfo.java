package com.example.model;

import java.util.List;

import lombok.Data;

@Data
public class TableInfo {
    private String packageName;
    private String projectName;
    private String url;
    private String username;
    private String password;
    private String tableName;
    private List<FieldInfo> fieldInfoList;
}

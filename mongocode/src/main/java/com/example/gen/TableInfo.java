package com.example.gen;

import java.util.List;

import lombok.Data;

@Data
public class TableInfo {
    private String tableName;
    private List<FieldInfo> fieldInfoList;
}

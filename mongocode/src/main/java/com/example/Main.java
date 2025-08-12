package com.example;

import java.util.List;

import com.example.gen.GainTable;
import com.example.gen.GenCode;
import com.example.model.TableInfo;

public class Main {
    public static void main(String[] args) {
        GainTable gainTable = new GainTable();
        gainTable.setDatabaseName("test");
        gainTable.setUsername("root");
        gainTable.setPassword("Mysql123");
        gainTable.setPackageName("com.demo");
        gainTable.setProjectName("demos");
        List<String> tableList = gainTable.fetchTableList();
        List<TableInfo> tableInfoList = gainTable.fetchTableInfo(tableList);
        try {
            GenCode.genCode(tableInfoList);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
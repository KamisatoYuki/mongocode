package com.example;

import java.util.List;

import com.example.gen.GainTable;
import com.example.gen.GenCode;
import com.example.model.ConnectionInfo;
import com.example.model.TableInfo;

public class Main {
    public static void main(String[] args) {
        ConnectionInfo connectionInfo = new ConnectionInfo();
        connectionInfo.setDatabaseName("test");
        connectionInfo.setUsername("root");
        connectionInfo.setPassword("Mysql123");
        connectionInfo.setPackageName("com.demo");
        connectionInfo.setProjectName("demos");
        List<TableInfo> tableInfoList = GainTable.getTableInfo(connectionInfo);
        try {
            GenCode.genCode(tableInfoList);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
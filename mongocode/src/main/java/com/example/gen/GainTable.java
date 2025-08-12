package com.example.gen;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.example.model.FieldInfo;
import com.example.model.TableInfo;
import com.example.utils.TranStrUtils;

import lombok.Data;

@Data
public class GainTable {
    private String databaseName;
    private String username;
    private String password;
    private String packageName;
    private String projectName;
    private List<String> tableNameList;

    private String getUrl() {
        return "jdbc:mysql://localhost:3306/" + databaseName
                + "?useSSL=false&allowPublicKeyRetrieval=true";
    }

    public List<String> fetchTableList() {
        String TABLE_SQL = "show table status";
        List<String> tableList = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(getUrl(), username, password);
                PreparedStatement ps = conn.prepareStatement(TABLE_SQL);
                ResultSet rs = ps.executeQuery();

        ) {
            while (rs.next()) {
                tableList.add(rs.getString("name"));
            }
        } catch (Exception e) {
            throw new RuntimeException("获取表信息失败", e);
        }
        return tableList;
    }

    public List<TableInfo> fetchTableInfo(List<String> tableList) {
        List<TableInfo> tableInfoList = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(getUrl(), username, password)) {
            for (String tableName : tableList) {
                String FIELD_SQL = "show full fields from " + tableName;

                TableInfo tableInfo = new TableInfo();
                tableInfoList.add(tableInfo);
                tableInfo.setTableName(tableName);
                tableInfo.setUrl(getUrl());
                tableInfo.setUsername(username);
                tableInfo.setPassword(password);
                tableInfo.setPackageName(packageName);
                tableInfo.setProjectName(projectName);
                List<FieldInfo> fieldInfoList = new ArrayList<>();
                tableInfo.setFieldInfoList(fieldInfoList);

                try (PreparedStatement ps = conn.prepareStatement(FIELD_SQL);
                        ResultSet rs = ps.executeQuery()

                ) {
                    while (rs.next()) {
                        String field = rs.getString("field");
                        String type = transforType(rs.getString("type"));
                        String key = rs.getString("key");

                        FieldInfo fieldInfo = new FieldInfo();
                        fieldInfo.setField(transforField(field));
                        fieldInfo.setUpperField(field.toUpperCase());
                        fieldInfo.setType(type);
                        fieldInfo.setPri("PRI".equals(key));
                        fieldInfoList.add(fieldInfo);
                    }
                } catch (Exception e) {
                    throw new RuntimeException("获取表" + tableName + "的字段失败", e);
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("获取表信息失败", e);
        }
        return tableInfoList;
    }

    private String transforType(String type) {
        if (type.contains("(")) {
            type = type.substring(0, type.indexOf("("));
        }
        List<String> date_type = Arrays.asList("datetime", "timestamp");
        List<String> int_type = Arrays.asList("int", "smallint", "tinyint");
        List<String> long_type = Arrays.asList("bigint");
        List<String> string_type = Arrays.asList("varchar", "char", "text");
        String res = null;
        if (date_type.contains(type)) {
            res = "Date";
        } else if (int_type.contains(type)) {
            res = "Integer";
        } else if (long_type.contains(type)) {
            res = "Long";
        } else if (string_type.contains(type)) {
            res = "String";
        } else {
            throw new RuntimeException(type + "未支持");
        }
        return res;
    }

    private String transforField(String name) {
        StringBuilder sb = new StringBuilder();
        String[] strs = name.split("_");
        sb.append(strs[0]);

        for (int i = 1; i < strs.length; i++) {
            sb.append(TranStrUtils.upperFirstLetter(strs[i]));
        }
        return sb.toString();
    }
}

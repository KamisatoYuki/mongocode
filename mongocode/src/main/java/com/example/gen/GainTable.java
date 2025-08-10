package com.example.gen;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GainTable {

    public static List<TableInfo> getTableInfo() {
        String url = "jdbc:mysql://localhost:3306/test";
        String username = "root";
        String password = "Mysql123";
        String TABLE_SQL = "show table status";

        List<TableInfo> tableInfoList = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(url, username, password);
                PreparedStatement ps = conn.prepareStatement(TABLE_SQL);
                ResultSet rs = ps.executeQuery();

        ) {
            while (rs.next()) {
                TableInfo tableInfo = new TableInfo();
                String name = rs.getString("name");
                tableInfo.setTableName(transforField(name, true));

                List<FieldInfo> fieldInfoList = getFieldInfo(conn, name);
                tableInfo.setFieldInfoList(fieldInfoList);
                tableInfoList.add(tableInfo);
            }
        } catch (Exception e) {
            throw new RuntimeException("获取表信息失败", e);
        }
        return tableInfoList;
    }

    public static List<FieldInfo> getFieldInfo(Connection conn, String tableName) {
        String FIELD_SQL = "show full fields from " + tableName;

        List<FieldInfo> fieldInfoList = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(FIELD_SQL);
                ResultSet rs = ps.executeQuery();

        ) {
            while (rs.next()) {
                String field = transforField(rs.getString("field"), false);
                String type = transforType(rs.getString("type"));
                String key = rs.getString("key");

                FieldInfo fieldInfo = new FieldInfo();
                fieldInfo.setField(field);
                fieldInfo.setType(type);
                fieldInfo.setPri("PRI".equals(key));
                fieldInfoList.add(fieldInfo);
            }
        } catch (Exception e) {
            throw new RuntimeException("获取表" + tableName + "的字段失败", e);
        }
        return fieldInfoList;
    }

    private static String transforType(String type) {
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

    private static String transforField(String name, boolean upperFirst) {
        StringBuilder sb = new StringBuilder();
        String[] strs = name.split("_");
        sb.append(upperFirst ? upperFirstLetter(strs[0]) : strs[0]);

        for (int i = 1; i < strs.length; i++) {
            sb.append(upperFirstLetter(strs[i]));
        }
        return sb.toString();
    }

    private static String upperFirstLetter(String str) {
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }
}

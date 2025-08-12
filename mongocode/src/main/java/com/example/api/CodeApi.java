package com.example.api;

import static io.javalin.apibuilder.ApiBuilder.post;

import java.util.List;

import com.example.gen.GainTable;
import com.example.gen.GenCode;
import com.example.model.TableInfo;

import io.javalin.config.RouterConfig;
import io.javalin.http.Context;

public class CodeApi {
    public void registerRoutes(RouterConfig app) {
        app.apiBuilder(() -> {
            post("/generator", this::doGenerator);
        });
    }

    public void doGenerator(Context ctx) {
        GainTable gainTable = ctx.bodyAsClass(GainTable.class);
        try {
            List<TableInfo> tableInfoList;
            if (gainTable.getTableNameList() == null || gainTable.getTableNameList().isEmpty()) {
                List<String> tableList = gainTable.fetchTableList();
                tableInfoList = gainTable.fetchTableInfo(tableList);
            } else {
                tableInfoList = gainTable.fetchTableInfo(gainTable.getTableNameList());
            }
            GenCode.genCode(tableInfoList);
            ctx.status(200).result("生成代码成功");
        } catch (Exception e) {
            ctx.status(500).result("生成代码失败");
        }
    }
}

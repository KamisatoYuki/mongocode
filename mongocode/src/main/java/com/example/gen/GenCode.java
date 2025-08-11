package com.example.gen;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

import com.example.model.TableInfo;
import com.example.utils.PathUtils;

import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.TemplateExceptionHandler;

public class GenCode {
    public static void genCode(List<TableInfo> tableInfoList)
            throws IOException, TemplateException {
        Configuration cfg = new Configuration(Configuration.VERSION_2_3_34);
        cfg.setClassForTemplateLoading(GenCode.class, "/template/");
        cfg.setDefaultEncoding("UTF-8");
        cfg.setTemplateExceptionHandler(TemplateExceptionHandler.RETHROW_HANDLER);
        cfg.setLogTemplateExceptions(false);
        cfg.setWrapUncheckedExceptions(true);
        cfg.setFallbackOnNullLoopVariable(false);
        cfg.setSQLDateAndTimeTimeZone(TimeZone.getDefault());

        String projectDir = System.getProperty("user.dir");
        for (TableInfo tableInfo : tableInfoList) {
            Map<String, String> pathMap = PathUtils.getPathMap(tableInfo);
            for (Map.Entry<String, String> entry : pathMap.entrySet()) {
                String filePath = entry.getValue();
                String tmpPath = projectDir + filePath.substring(0, filePath.lastIndexOf("/"));
                File file = new File(tmpPath);
                if (!file.exists()) {
                    file.mkdirs();
                }

                try (Writer out = new FileWriter(projectDir + filePath)) {
                    Template temp = cfg.getTemplate(entry.getKey());
                    temp.process(tableInfo, out);
                } catch (Exception e) {
                    throw new RuntimeException("生成" + tableInfo.getTableName() + "文件失败", e);
                }
            }
        }
    }
}

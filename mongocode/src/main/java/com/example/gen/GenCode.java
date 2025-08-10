package com.example.gen;

import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.TimeZone;

import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.TemplateExceptionHandler;

public class GenCode {
    public static void genCode() throws IOException, TemplateException {
        Configuration cfg = new Configuration(Configuration.VERSION_2_3_34);
        cfg.setClassForTemplateLoading(GenCode.class, "/template/");
        cfg.setDefaultEncoding("UTF-8");
        cfg.setTemplateExceptionHandler(TemplateExceptionHandler.RETHROW_HANDLER);
        cfg.setLogTemplateExceptions(false);
        cfg.setWrapUncheckedExceptions(true);
        cfg.setFallbackOnNullLoopVariable(false);
        cfg.setSQLDateAndTimeTimeZone(TimeZone.getDefault());

        Product latest = new Product();
        latest.setUrl("products/哈哈哈哈.html");
        latest.setName("green mouse");

        // 掉方法获取对象
        Template temp = cfg.getTemplate("test.ftl");
        Writer out = new FileWriter("./test.txt");

        temp.process(latest, out);
        out.close();
    }

    public static void main(String[] args) {
        try {
            genCode();
        } catch (IOException | TemplateException e) {
            e.printStackTrace();
        }
    }
}

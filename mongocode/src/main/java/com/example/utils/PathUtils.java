package com.example.utils;

import java.util.HashMap;
import java.util.Map;

import com.example.model.TableInfo;

public class PathUtils {
    public static Map<String, String> getPathMap(TableInfo tableInfo) {
        String tableName = tableInfo.getTableName();
        String packageName = tableInfo.getPackageName();
        String projectName = tableInfo.getProjectName();
        String basePath = "/main/java/" + packageName.replace(".", "/") + "/" + projectName;

        Map<String, String> pathMap = new HashMap<>();
        pathMap.put("common/BaseResponse.ftl", basePath + "/common/BaseResponse.java");
        pathMap.put("common/BusinessException.ftl", basePath + "/common/BusinessException.java");
        pathMap.put("common/ErrorCode.ftl", basePath + "/common/ErrorCode.java");
        pathMap.put("common/GlobalExceptionHandler.ftl", basePath + "/common/GlobalExceptionHandler.java");
        pathMap.put("common/ResultUtils.ftl", basePath + "/common/ResultUtils.java");
        pathMap.put("utils/PageUtils.ftl", basePath + "/utils/PageUtils.java");
        pathMap.put("DemoApplication.ftl",
                basePath + TranStrUtils.upperFirstLetter(tableName) + "Application.java");
        pathMap.put("pom.xml.ftl", basePath + "/pom.xml");
        pathMap.put("application.yml.ftl", "/main/resources/application.yml");

        pathMap.put("controller/DemoController.ftl",
                basePath + "/controller/" + TranStrUtils.upperFirstLetter(tableName)
                        + "Controller.java");
        pathMap.put("mapper/DemoMapper.ftl",
                basePath + "/mapper/" + TranStrUtils.upperFirstLetter(tableName) + "Mapper.java");
        pathMap.put("service/DemoService.ftl",
                basePath + "/service/" + TranStrUtils.upperFirstLetter(tableName) + "Service.java");
        pathMap.put("service/impl/DemoServiceImpl.ftl",
                basePath + "/service/impl/" + TranStrUtils.upperFirstLetter(tableName)
                        + "ServiceImpl.java");

        pathMap.put("model/entity/Demo.ftl",
                basePath + "/model/entity/" + TranStrUtils.upperFirstLetter(tableName) + ".java");
        pathMap.put("model/vo/DemoVO.ftl",
                basePath + "/model/vo/" + TranStrUtils.upperFirstLetter(tableName) + ".java");
        pathMap.put("model/dto/PageDTO.ftl", basePath + "/model/dto/PageDTO.java");
        pathMap.put("model/dto/demo/DemoAddDTO.ftl",
                basePath + "/model/dto/" + tableName + "/" + TranStrUtils.upperFirstLetter(tableName)
                        + "AddDTO.java");
        pathMap.put("model/dto/demo/DemoQueryDTO.ftl", basePath + "/model/dto/" + tableName + "/"
                + TranStrUtils.upperFirstLetter(tableName) + "QueryDTO.java");
        pathMap.put("model/dto/demo/DemoUpdateDTO.ftl", basePath + "/model/dto/" + tableName + "/"
                + TranStrUtils.upperFirstLetter(tableName) + "UpdateDTO.java");
        return pathMap;
    }
}

package ${packageName}.${projectName}.model.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ${tableName?cap_first}VO {
<#list fieldInfoList as fieldInfo>
    private ${fieldInfo.type} ${fieldInfo.field};
</#list>
}

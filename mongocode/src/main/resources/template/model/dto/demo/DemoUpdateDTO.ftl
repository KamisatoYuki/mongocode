package ${packageName}.${projectName}.model.dto.${tableName};

import lombok.Data;

@Data
public class ${tableName?cap_first}UpdateDTO {
<#list fieldInfoList as fieldInfo>
    private ${fieldInfo.type} ${fieldInfo.field};
</#list>
}

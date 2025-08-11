package ${packageName}.${projectName}.model.dto.${tableName};

import lombok.Data;

@Data
public class ${tableName?cap_first}AddDTO {
<#list fieldInfoList as fieldInfo>
    private ${fieldInfo.type} ${fieldInfo.field};
</#list>
}

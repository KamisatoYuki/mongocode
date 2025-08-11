package ${packageName}.${projectName}.model.dto.${tableName};

import ${packageName}.${projectName}.model.dto.PageDTO;
import com.mybatisflex.core.paginate.Page;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class ${tableName?cap_first}QueryDTO extends PageDTO {
<#list fieldInfoList as fieldInfo>
    private ${fieldInfo.type} ${fieldInfo.field};
</#list>
}

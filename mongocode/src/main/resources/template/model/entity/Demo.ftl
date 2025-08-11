package ${packageName}.${projectName}.model.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import lombok.Data;
import java.util.Date;

@Data
@Table("${tableName}")
public class ${tableName?cap_first} {
<#list fieldInfoList as fieldInfo>
<#if fieldInfo.pri==true>
    @Id(keyType=KeyType.Auto)
    private ${fieldInfo.type} ${fieldInfo.field};
<#else>
    private ${fieldInfo.type} ${fieldInfo.field};
</#if>
</#list>
}
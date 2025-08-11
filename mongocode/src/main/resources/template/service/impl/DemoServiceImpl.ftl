package ${packageName}.${projectName}.service.impl;

import ${packageName}.${projectName}.mapper.${tableName?cap_first}Mapper;
import ${packageName}.${projectName}.model.entity.${tableName?cap_first};
import ${packageName}.${projectName}.service.${tableName?cap_first}Service;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class ${tableName?cap_first}ServiceImpl extends ServiceImpl<${tableName?cap_first}Mapper, ${tableName?cap_first}> implements ${tableName?cap_first}Service {
}

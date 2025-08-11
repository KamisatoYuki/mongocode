package ${packageName}.${projectName}.controller;

import ${packageName}.${projectName}.common.BaseResponse;
import ${packageName}.${projectName}.common.BusinessException;
import ${packageName}.${projectName}.common.ErrorCode;
import ${packageName}.${projectName}.common.ResultUtils;
import ${packageName}.${projectName}.model.dto.${tableName}.${tableName?cap_first}AddDTO;
import ${packageName}.${projectName}.model.dto.${tableName}.${tableName?cap_first}QueryDTO;
import ${packageName}.${projectName}.model.dto.${tableName}.${tableName?cap_first}UpdateDTO;
import ${packageName}.${projectName}.model.entity.${tableName?cap_first};
import ${packageName}.${projectName}.model.vo.${tableName?cap_first}VO;
import ${packageName}.${projectName}.service.${tableName?cap_first}Service;
import ${packageName}.${projectName}.utils.PageUtils;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.If;
import com.mybatisflex.core.query.QueryWrapper;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

import static ${packageName}.${projectName}.model.entity.table.${tableName?cap_first}TableDef.${tableName?cap_first};

@RestController
@RequestMapping("/${tableName}")

public class ${tableName?cap_first}Controller {
    @Resource
    private ${tableName?cap_first}Service ${tableName}Service;

    @PostMapping("/add")
    public BaseResponse<Boolean> add${tableName?cap_first}(@RequestBody ${tableName?cap_first}AddDTO ${tableName}AddDTO){
        if (${tableName}AddDTO==null){
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        ${tableName?cap_first} ${tableName}=new ${tableName?cap_first}();
        BeanUtils.copyProperties(${tableName}AddDTO,${tableName});
        boolean isSuccess = ${tableName}Service.save(${tableName});
        return ResultUtils.success(isSuccess);
    }

    @PostMapping("/add/batch")
    public BaseResponse<Boolean> add${tableName?cap_first}Batch(@RequestBody List<${tableName?cap_first}AddDTO> ${tableName}AddDTO){
        if (${tableName}AddDTO==null||${tableName}AddDTO.stream().anyMatch(Objects::isNull)){
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        List<${tableName?cap_first}> ${tableName}List=${tableName}AddDTO.stream().map(dto->{
            ${tableName?cap_first} ${tableName}=new ${tableName?cap_first}();
            BeanUtils.copyProperties(dto,${tableName});
            return ${tableName};
        }).toList();
        boolean isSuccess = ${tableName}Service.saveBatch(${tableName}List);
        return ResultUtils.success(isSuccess);
    }

    @PutMapping("/update")
    public BaseResponse<Boolean> update${tableName?cap_first}(@RequestBody ${tableName?cap_first}UpdateDTO ${tableName}UpdateDTO){
        if (${tableName}UpdateDTO==null){
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        ${tableName?cap_first} ${tableName}=new ${tableName?cap_first}();
        BeanUtils.copyProperties(${tableName}UpdateDTO,${tableName});
        boolean isSuccess = ${tableName}Service.updateById(${tableName});
        return ResultUtils.success(isSuccess);
    }

    @PutMapping("/update/batch")
    public BaseResponse<Boolean> update${tableName?cap_first}Batch(@RequestBody List<${tableName?cap_first}UpdateDTO> ${tableName}UpdateDTO){
        if (${tableName}UpdateDTO==null||${tableName}UpdateDTO.stream().anyMatch(Objects::isNull)){
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        List<${tableName?cap_first}> ${tableName}List=${tableName}UpdateDTO.stream().map(dto->{
            ${tableName?cap_first} ${tableName}=new ${tableName?cap_first}();
            BeanUtils.copyProperties(dto,${tableName});
            return ${tableName};
        }).toList();
        boolean isSuccess = ${tableName}Service.updateBatch(${tableName}List);
        return ResultUtils.success(isSuccess);
    }

    @DeleteMapping("/delete")
    public BaseResponse<Boolean> delete${tableName?cap_first}(@RequestParam String id){
        if (id==null){
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        boolean isSuccess = ${tableName}Service.removeById(id);
        return ResultUtils.success(isSuccess);
    }

    @DeleteMapping("/delete/batch")
    public BaseResponse<Boolean> delete${tableName?cap_first}Batch(@RequestParam List<String> ids){
        if (ids==null||ids.isEmpty()){
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        boolean isSuccess = ${tableName}Service.removeByIds(ids);
        return ResultUtils.success(isSuccess);
    }

    @GetMapping("/get")
    public BaseResponse<Page<${tableName?cap_first}VO>> get${tableName?cap_first}(@RequestBody ${tableName?cap_first}QueryDTO ${tableName}QueryDTO){
        if (${tableName}QueryDTO==null){
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        ${tableName?cap_first} ${tableName}=new ${tableName?cap_first}();
        BeanUtils.copyProperties(${tableName}QueryDTO,${tableName});
        Integer integer=10;
        QueryWrapper queryWrapper = QueryWrapper.create()
                .select()
                .from(${tableName?upper_case})
                .and(${tableName?upper_case}.USER_ACCOUNT.like(user.getUserAccount(),If::hasText))
                .and(${tableName?upper_case}.USER_PASSWORD.like(user.getUserPassword(),If::hasText))
                .and(${tableName?upper_case}.USER_NAME.like(user.getUserName(),If::hasText))
                .and(${tableName?upper_case}.USER_AVATAR.like(user.getUserAvatar(),If::hasText))
                .and(${tableName?upper_case}.USER_PROFILE.like(user.getUserProfile(),If::hasText))
                .and(${tableName?upper_case}.USER_ROLE.like(user.getUserRole(),If::hasText));

        Page<${tableName?cap_first}> ${tableName}Page = ${tableName}Service.page(new Page<>(${tableName}QueryDTO.getPageNumber(), ${tableName}QueryDTO.getPageSize(), integer), queryWrapper);
        return ResultUtils.success(PageUtils.convert(${tableName}Page,${tableName?cap_first}VO::new));

    }

    @GetMapping("/get/{id}")
    public BaseResponse<${tableName?cap_first}VO> get${tableName?cap_first}ById(@PathVariable String id){
        if (id==null){
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        ${tableName?cap_first} ${tableName} = ${tableName}Service.getById(id);
        ${tableName?cap_first}VO ${tableName}VO=new ${tableName?cap_first}VO();
        BeanUtils.copyProperties(${tableName},${tableName}VO);
        return ResultUtils.success(${tableName}VO);
    }
}

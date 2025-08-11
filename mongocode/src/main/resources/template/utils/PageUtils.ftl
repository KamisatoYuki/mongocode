package ${packageName}.${projectName}.utils;

import com.mybatisflex.core.paginate.Page;
import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.function.Supplier;

public class PageUtils {
    public static <T,V> Page<V> convert(Page<T> page, Supplier<V> supplier){
        Page<V> voPage=new Page<>(page.getPageNumber(),page.getPageSize(),page.getTotalRow());
        List<V> voList = page.getRecords().stream().map(record -> {
            V vo = supplier.get();
            BeanUtils.copyProperties(record, vo);
            return vo;
        }).toList();
        voPage.setRecords(voList);
        return voPage;
    }
}

package ${packageName}.${projectName};

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("${packageName}.${projectName}.mapper")
public class ${projectName}Application {

    public static void main(String[] args) {
        SpringApplication.run(${projectName}Application.class, args);
    }

}

package qrsoft.sparkrdd;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * @ClassName SpringRddApplication
 * @Description
 * @Author zh
 * @Date 2021/4/19 14:20
 */
@EnableScheduling
@SpringBootApplication(scanBasePackages = {"qrsoft.sparkrdd", "qrsoft.common"})
public class SparkRddApplication  {

    public static void main(String[] args) {
        SpringApplication.run(SparkRddApplication.class,args);
    }
}

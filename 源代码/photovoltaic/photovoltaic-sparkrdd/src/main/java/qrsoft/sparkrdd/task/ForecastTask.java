package qrsoft.sparkrdd.task;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import qrsoft.sparkrdd.service.ForecastService;


/**
 * @ClassName ForecastTask
 * @Description  spark预测任务
 * @Author zh
 * @Date 2021/4/19 14:26
 */
@Component
public class ForecastTask {

    @Autowired
    private ForecastService statisticService;

    /**
     * 执行预测任务
     * <p>
     * 每天0时1分的时候执行一次预测任务。
     */
    @Scheduled(cron = "0 1 0 * * ?")
    public void statistic() {
        System.out.println("预测任务开始执行。");
        statisticService.run();
        System.out.println("预测任务结束。");
    }
}

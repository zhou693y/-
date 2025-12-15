package qrsoft.sparkrdd.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.apache.spark.SparkConf;
import org.apache.spark.api.java.JavaRDD;
import org.apache.spark.api.java.JavaSparkContext;
import org.apache.spark.mllib.linalg.Vectors;
import org.apache.spark.mllib.regression.LabeledPoint;
import org.apache.spark.mllib.regression.LinearRegressionModel;
import org.apache.spark.mllib.regression.LinearRegressionWithSGD;
import org.apache.spark.sql.SparkSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import qrsoft.common.constant.BaseConstant;
import qrsoft.common.entity.StationDailyPower;
import qrsoft.common.entity.StationForecast;
import qrsoft.sparkrdd.mapper.StationDailyPowerMapper;
import qrsoft.sparkrdd.mapper.StationForecastMapper;
import qrsoft.sparkrdd.utils.DateUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

/**
 * @ClassName StatisticService
 * @Description
 * @Author zh
 * @Date 2021/4/19 18:32
 */
@Service
public class ForecastService {

	@Autowired
	private StationDailyPowerMapper dailyPowerMapper;
	@Autowired
    private StationForecastMapper forecastMapper;

	private static SparkSession spark;
	private static JavaSparkContext sc;

    @Transactional
    public void run() {

		SparkConf conf = new SparkConf().setAppName("forecast").setMaster("local[*]");

		spark = SparkSession.builder().config(conf).getOrCreate();

		sc = new JavaSparkContext(spark.sparkContext());
		JavaRDD<LabeledPoint> trainRDD = getTrainRDD();
		//rdd持久化内存中
		trainRDD.cache();
		//线性回归 进行训练 ，训练参数为训练数据集合、迭代次数、梯度下降步长 。训练参数需要不断尝试，找到合适的值。
		LinearRegressionModel linearModel = LinearRegressionWithSGD.train(trainRDD.rdd(), 13, 0.01);

		// 获取未来三十天
		List<String> nextThityDay = DateUtils.nextThityDay();

		//清空预测表中数据
        forecastMapper.delete(null);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		// 遍历未来三十天列表
		for (String dateStr : nextThityDay) {
			// 月
			Double month = Double.valueOf(dateStr.substring(5, 7));
			// 日
			Double day = Double.valueOf(dateStr.substring(8));
			// 传入电站ID、月、日  进行预测
			double predictPower = linearModel.predict(Vectors.dense(new double[]{BaseConstant.STATION, month, day}));

			//插入预测表数据
            StationForecast forecast = new StationForecast();
            forecast.setStation(BaseConstant.STATION);
            forecast.setDailyPower(predictPower);
            try {
                forecast.setPowerDate(sdf.parse(dateStr));
            } catch (ParseException e) {
                e.printStackTrace();
            }

            forecastMapper.insert(forecast);
		}
		sc.stop();
		spark.stop();
	}

	/**
	 * @Description 构造训练的数据集
	 * @Date 2021/4/26 15:29

	 * @return: org.apache.spark.api.java.JavaRDD<org.apache.spark.mllib.regression.LabeledPoint>
	 **/
	public JavaRDD<LabeledPoint> getTrainRDD() {
        List<LabeledPoint> dataList = new ArrayList<>();
        // 获取MySQL中station_daily_power表中每天历史发电记录
		List<StationDailyPower> list = dailyPowerMapper.selectList(new QueryWrapper<StationDailyPower>().orderByDesc("power_date").last("limit 4000"));

		list.forEach(item -> {
            System.out.println(item.getPowerDate());
			// 电站ID
			Double stationId = Double.parseDouble(item.getStation() + "");
			// 月
			Double month = Double.valueOf(item.getPowerDate().substring(5, 7));
			// 日
			Double day = Double.valueOf(item.getPowerDate().substring(8));
			// 发电量
			Double power = item.getInPower();
			// 特征向量为：电站ID、月、日
			double[] data = new double[]{stationId, month, day};
			LabeledPoint p = new LabeledPoint(power, Vectors.dense(data));
			dataList.add(p);
		});
		return sc.parallelize(dataList);
	}
}

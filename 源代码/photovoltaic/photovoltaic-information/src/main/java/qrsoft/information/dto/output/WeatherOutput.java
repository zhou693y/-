package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.Weather;

import java.math.BigDecimal;

/**
 * @author Created by Young on 2021/4/25
 */
@Data
public class WeatherOutput {
    /**
     * 辐照度
     */
    @ApiModelProperty("辐照度")
    private Double irradiance;

    /**
     * 环境温度
     */
    @ApiModelProperty("环境温度")
    private Double ambientTemperature;

    /**
     * 电池板温度
     */
    @ApiModelProperty("电池板温度")
    private Double batteryPanelTemperature;

    /**
     * 风速
     */
    @ApiModelProperty("风速")
    private Double windSpeed;

    /**
     * 风向
     */
    @ApiModelProperty("风向")
    private Double windDirection;

    public static WeatherOutput entityToOutput(Weather weather) {
        WeatherOutput output = new WeatherOutput();
        if (weather == null) {
            return output;
        }
        output.setIrradiance(new BigDecimal(weather.getIrradiance()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
        output.setAmbientTemperature(new BigDecimal(weather.getAmbientTemperature()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
        output.setBatteryPanelTemperature(new BigDecimal(weather.getBatteryPanelTemperature()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
        output.setWindSpeed(weather.getWindSpeed());
        output.setWindDirection(weather.getWindDirection());
        return output;

    }
}

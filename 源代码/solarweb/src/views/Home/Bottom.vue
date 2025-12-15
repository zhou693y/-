<template>
  <el-row :gutter="20" class="mt20">
    <el-col :span="16">
      <div class="grid-content">
        <div class="echarts" ref="echarts" :style="{width: '100%', height: '100%'}"></div>
      </div>
    </el-col>
    <el-col :span="8">
      <div class="grid-content" style="padding:0 20px">
        <div class="title">天气信息</div>
        <el-row :gutter="24">
          <el-col class="el-col-sm-4-8">
            <div class="weather-bg">
              <i class="ico">
                <img src="../../assets/images/tq_01.png" alt>
              </i>
              <div class="text">
                辐<br>照<br>度
              </div>
              <div class="unit">
                <span>{{weatherArray.irradiance}}w/㎡</span> 
              </div>
            </div>
          </el-col>
          <el-col class="el-col-sm-4-8">
            <div class="weather-bg">
              <i class="ico">
                <img src="../../assets/images/tq_02.png" alt>
              </i>
              <div class="text">
                环<br>境<br>温<br>度
              </div>
              <div class="unit">
                <span>{{weatherArray.ambientTemperature}}℃</span> 
              </div>
            </div>
          </el-col>
          <el-col class="el-col-sm-4-8">
            <div class="weather-bg">
              <i class="ico">
                <img src="../../assets/images/tq_03.png" alt>
              </i>
              <div class="text">
                电<br>池<br>板<br>温<br>度
              </div>
              <div class="unit">
                <span>{{weatherArray.batteryPanelTemperature}}℃</span> 
              </div>
            </div>
          </el-col>
          <el-col class="el-col-sm-4-8">
            <div class="weather-bg">
              <i class="ico">
                <img src="../../assets/images/tq_04.png" alt>
              </i>
              <div class="text">
                风<br>速
              </div>
              <div class="unit">
                <span>{{weatherArray.windSpeed}}m/s</span> 
              </div>
            </div>
          </el-col>
          <el-col class="el-col-sm-4-8">
            <div class="weather-bg">
              <i class="ico">
                <img src="../../assets/images/tq_05.png" alt>
              </i>
              <div class="text">
                风<br>向
              </div>
              <div class="unit">
                <span>{{weatherArray.windDirection}}°</span>
              </div>
            </div>
          </el-col>
        </el-row>
      </div>
    </el-col>
  </el-row>
</template>

<script>
import ECharts from "echarts";
import { getStationNextThirtyDayPower,getWeather } from "@/api/Home/Home";
export default {
  name: "Bottom",
  data: function() {
    return {
      myChart: {},
      weatherArray: [],
      dataList:[],
    };
  },
  mounted() {
    this.initECharts()
    this.getEchart();
    this.weather();
  },
  methods: {
    
    initECharts() {
      let echarts = require("echarts");
      this.myChart = echarts.init(this.$refs["echarts"]);
    },
    
    getEchart() {
      getStationNextThirtyDayPower().then(data => {
        if (data.successful && !!data.resultValue) {
          this.dataList = data.resultValue;
          this.echart(this.dataList);
        } else {
          this.$message.error(data.resultHint);
        }
      })
    },
    
    echart(list) {
      var dataName = [];
      var data = [];
      for (let index = 0; index < list.length; index++) {
        dataName.push(list[index].powerDate.substr(5, 5));
        data.push(list[index].powerRatio);
      }
      
      let option = {
          title: {
              text: "预计未来30天发电量",
              top: 15,
              left: 15,
              textStyle: {
                  color: "#fff",
                  fontWeight: 'normal',
              }
          },
          tooltip: {
              trigger: "axis",
              axisPointer: {
                  type: "line",
                  lineStyle: {
                      type: "dashed",
                      color: "#f39426"
                  }
              },
              formatter: function (p) {
                  return '日期：' + p[0].name + '<br>' + '发电量：' + p[0].value + ' kW·h';
              }
          },
          grid: {
              top: 80,
              left: 40,
              right: 30,
              bottom: "3%",
              containLabel: true
          },
          xAxis: {
              boundaryGap: false,
              splitLine: {
                  show: false
              },
              axisLine: {
                  show: true,
                  lineStyle: {
                      color: "#d2dde7"
                  }
              },
              axisLabel: {
                  show: true,
                  interval: 0,
                  rotate: 55,
                  margin: 15,
                  textStyle: {
                      color: "#bac8d5",
                      fontSize: 14
                  }
              },
              axisTick: {
                  show: false
              },
              axisPointer: {
                  triggerTooltip: true
              },
              data: dataName
          },
          yAxis: {
              type: "value",
              name: "kW·h",
              nameTextStyle: {
                  padding: [0, 40, 0, 0]
              },
              axisLine: {
                  show: false,
                  lineStyle: {
                      color: "#bac8d5"
                  }
              },
              axisTick: {
                  show: false
              },
              splitLine: {
                  lineStyle: {
                      color: "#d2dde7"
                  }
              },
              axisLabel: {
                  textStyle: {
                      color: "#bac8d5",
                      fontSize: 14
                  },
                  formatter: "{value}"
              }
          },
          series: [
              {
                  type: "line",
                  symbol: "none",
                  smooth: true,
                  // symbolSize: 6,
                  lineStyle: {
                      normal: {
                          width: 3,
                          color: "#2566b9"
                      }
                  },
                  areaStyle: {
                      normal: {
                          opacity: 0.9,
                          color: new ECharts.graphic.LinearGradient(
                              0,
                              0,
                              0,
                              1,
                              [
                                  {
                                      offset: 0.2,
                                      color: "#249abb"
                                  },
                                  {
                                      offset: 1,
                                      color: "rgba(255,255,255, .2)"
                                  }
                              ],
                              false
                          )
                      }
                  },
                  itemStyle: {
                      normal: {
                          color: "#f39426"
                      }
                  },
                  data: data
              }
          ]
      };
      this.myChart.setOption(option);
      
      
     
    },
    
    weather() {
      getWeather().then(data => {
        if (data.successful) {
          this.weatherArray = data.resultValue;
        } else {
          this.$message.error(data.resultHint);
        }
      });
    },
    
   
  }
};
</script>

<style scoped>
.title {
  font-size: 18px;
  color: #fff;
  line-height: 55px;
}
.grid-content {
  overflow: hidden;
  position: relative;
  background: #082540;
  height: 365px;
  border-radius: 10px;
  -moz-box-shadow: 0px 0px 10px rgba(19, 47, 154, 0.19);
  -webkit-box-shadow: 0px 0px 10px rgba(19, 47, 154, 0.19);
  box-shadow: 0px 0px 10px rgba(19, 47, 154, 0.19);
}
.weather-bg {
  text-align: center;
  background: #275575;
  border-radius: 10px;
  height: 290px;
  font-size: 16px;
  color: #364554;
}
.weather-bg .ico {
  height: 86px;
  display: block;
  padding: 20px 0;
}
.weather-bg .text {
  height: 140px;
  color: #fff;
}
.weather-bg .unit span {
  font-size: 17px;
  font-family: Arial, Helvetica, sans-serif;
  color: #fff;
}
.el-col-sm-4-8 {
  width: 20%;
}

.mt20 {
  margin-top: 20px;
}
@media (max-width: 1440px) {
  .grid-content {
    height: 265px;
  }
  .weather-bg {
    height: auto;
  }
  .weather-bg .text{
    height: 100px;
    font-size: 14px;
  }
  .weather-bg .ico {
    height: 66px;
    padding: 10px 0;
  }
  .weather-bg .unit {
    font-size: 12px;
    padding-bottom: 10px
  }
  .weather-bg .unit span {
    font-size: 18px;
  }
  
  .mt20 {
    margin-top: 20px;
  }
}
</style>

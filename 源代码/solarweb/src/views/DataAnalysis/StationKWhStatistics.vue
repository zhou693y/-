<template>
  <div>
    <el-form ref="searchForm" :inline="true" :model="searchForm">
      <el-form-item label="查询类型：">
        <el-select v-model="searchForm.type" @change="changeType">
          <el-option label="天" value="0"></el-option>
          <el-option label="月" value="1"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="日期：">
        <el-date-picker
          type="daterange"
          value-format="yyyy-MM-dd"
          :format="dateFormat"
          v-model="dates"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :clearable="false"
        ></el-date-picker>
      </el-form-item>
      <el-form-item class="fl_r">
        <el-button type="primary" @click="getDataList" icon="el-icon-search">
          查询
        </el-button>
      </el-form-item>
    </el-form>

    <div class="echarts_bg" v-show="showEcharts">
      <div class="echarts" ref="echarts"></div>
    </div>

    <el-table v-loading="loading" :data="dataList" border stripe>
      <el-table-column type="index" label="#"></el-table-column>
      <el-table-column prop="powerDate" label="发电日期"></el-table-column>
      <el-table-column prop="kwh" label="发电量(kWh)"></el-table-column>
      <el-table-column prop="radiation" label="	辐照量(Wh/㎡)"></el-table-column>
      <el-table-column prop="powerRatio" label="发电效率(%)"></el-table-column>
    </el-table>
  </div>
</template>

<script>
  import {getStationKWhPage} from '@/api/DataAnalysis/dataAnalysis'
  import {getCurrentDate,getCurrentMonthFirstDay,compareGTOneMonth} from '@/utils/date'

  export default {
    name: "StationKWhStatistics",
    data() {
      return {
        searchForm: {
          type: "0"
        },
        dateFormat: "yyyy-MM-dd",
        loading: false,
        dataList: [],
        dates:[getCurrentMonthFirstDay(),getCurrentDate()],
        myCharts: null,
        chartTitle: "发电量统计",
        showEcharts:true
      }
    },
    mounted() {
      this.initECharts();
      this.getDataList();
    },
    methods: {
      initECharts() {
        let echarts = require("echarts");
        this.myCharts = echarts.init(this.$refs["echarts"]);
      },
      
      changeType(value) {
        if (value == 0) {
          this.dateFormat = "yyyy-MM-dd";
        } else if (value == 1) {
          this.dateFormat = "yyyy-MM";
        }
      },
      
      getDataList() {
        this.searchForm.start = "";
        this.searchForm.end = "";
        if(!!this.dates && this.dates.length > 0){
          this.searchForm.start = this.dates[0];
          this.searchForm.end = this.dates[1];
          if(this.searchForm.type == "0" && compareGTOneMonth(this.dates[0],this.dates[1])){
            this.$message.error("选择时间不能超过一个月");
            return;
          }
        }
        this.loading = true;
        this.showEcharts = false;
        getStationKWhPage(this.searchForm).then(data => {
          this.loading = false;
          if (data.successful && !!data.resultValue) {
            this.dataList = data.resultValue;
            if(this.dataList.length > 0){
              this.showEcharts = true;
              this.setEchartsOption(this.dataList);
            }
          } else {
            this.$message.error(data.resultHint);
          }
        })
      },
      
      setEchartsOption(list){
        let powerDateArr = [];
        let powerRatioArr = [];
        let radiationArr = [];
        let kwhArr = [];
        
        list.forEach(item => {
          if(this.searchForm.type == "0"){
            item.powerDate = item.powerDateDay;
            powerDateArr.push(item.powerDateDay);
          }else {
            item.powerDate = item.powerDateMonth;
            powerDateArr.push(item.powerDateMonth);
          }
          powerRatioArr.push(item.powerRatio);
          radiationArr.push(item.radiation);
          kwhArr.push(item.kwh);
        })
        let option = {
          title: {
            left: 'center',
            text: this.chartTitle,
          },
          color: ['#87D6C6', '#CCCCCC', '#54cdb4'],
          grid: {
            left: '7%',
            right: '13%'
          },
          tooltip: {
            trigger: 'axis',
            axisPointer: {
              type: 'shadow',
              shadowStyle: {
                opacity: 0.3
              }
            }
          },
          legend: {
            data: ['辐照量', '发电量', '发电效率'],
            bottom: 0
          },
          xAxis: [
            {
              type: 'category',
              data: powerDateArr,
              splitLine: {
                show: false
              },
              axisLabel: {
                rotate: powerDateArr.length > 15 ? 45 : 0,
              }
            }
          ],
          yAxis: [
            {
              type: 'value',
              name: '辐照量',
              nameTextStyle: {
                align: "left"
              },
              nameGap: 20,
              position: 'right',
              splitLine: {
                show: false
              },
              axisLine: {
                show: false,
              },
              axisLabel: {
                formatter: '{value} Wh/㎡'
              },
              axisTick: {
                show: false
              }
            },
            {
              type: 'value',
              name: '发电量',
              nameTextStyle: {
                align: "right"
              },
              nameGap: 20,
              position: 'left',
              splitLine: {
                show: false
              },
              axisLine: {
                show: false,
              },
              axisLabel: {
                formatter: '{value} kWh'
              },
              axisTick: {
                show: false
              }
            },
            {
              type: 'value',
              name: '发电效率',
              nameTextStyle: {
                align: "left"
              },
              nameGap: 20,
              position: 'right',
              splitLine: {
                show: false
              },
              offset: 90,
              axisLine: {
                show: false,
              },
              axisLabel: {
                formatter: '{value} %'
              },
              axisTick: {
                show: false
              }
            }
          ],
          series: [
            {
              name: '辐照量',
              type: 'line',
              data: radiationArr,
              symbol:"circle",
              yAxisIndex: 0,
              areaStyle: {}
            },
            {
              name: '发电量',
              type: 'bar',
              itemStyle: {
                borderType: "solid",
                borderWidth: 1,
                borderColor: "white"
              },
              barWidth: '60%',
              yAxisIndex: 1,
              data: kwhArr
            },
            {
              name: '发电效率',
              type: 'line',
              symbol:"diamond",
              smooth: true,
              yAxisIndex: 2,
              data: powerRatioArr
            }
          ]
        };
        this.myCharts.setOption(option);
      }
    }
  }
</script>

<style scoped>
  .echarts_bg {
    background: white;
    padding: 20px 0px;
  }

  .echarts {
    height: 350px;
  }
</style>

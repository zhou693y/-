<template>
  <div>
    <el-form ref="searchForm" :inline="true" :model="searchForm">
      <el-form-item label="日期：">
        <el-date-picker
          type="daterange"
          format="yyyy-MM-dd"
          value-format="yyyy-MM-dd"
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
      <el-table-column prop="time" label="日期"></el-table-column>
      <el-table-column prop="reality" label="实际发电量"></el-table-column>
      <el-table-column prop="predict" label="预计发电量"></el-table-column>
    </el-table>
  </div>
</template>

<script>
  import {getForecastActualKWhPage} from '@/api/DataAnalysis/dataAnalysis'
  import {getCurrentDate,getCurrentMonthFirstDay,compareGTOneMonth,sortByDateAsc} from '@/utils/date'

  export default {
    name: "ForecastActualKWhCompare",
    data() {
      return {
        searchForm: {},
        loading: false,
        dataList: [],
        dates:[getCurrentMonthFirstDay(),getCurrentDate()],
        myCharts: null,
        chartTitle: "发电量预计发电量对比",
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
      
      getDataList() {
        this.searchForm.start = "";
        this.searchForm.end = "";
        if(!!this.dates && this.dates.length > 0){
          this.searchForm.start = this.dates[0];
          this.searchForm.end = this.dates[1];
          if(compareGTOneMonth(this.dates[0],this.dates[1])){
            this.$message.error("选择时间不能超过一个月");
            return;
          }
        }
        this.loading = true;
        this.showEcharts = false;
        getForecastActualKWhPage(this.searchForm).then(data => {
          this.loading = false;
          if (data.successful && !!data.resultValue) {
            this.dataList = data.resultValue.sort(sortByDateAsc);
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
        let realityArr = [];
        let predictArr = [];
        let dateArr = [];
        list.forEach(item => {
          realityArr.push(item.reality);
          predictArr.push(item.predict);
          dateArr.push(item.time);
        })
        let option = {
          title: {
            left: 'center',
            text: this.chartTitle,
          },
          color: ['#87D6C6', '#CCCCCC'],
          grid: {
            left: '7%',
            right: '5%'
          },
          tooltip: {
            trigger: 'axis',
          },
          legend: {
            data: ['实际发电量', '预测发电量'],
            bottom: 0
          },
          xAxis: [
            {
              type: 'category',
              data: dateArr,
              splitLine: {
                show: false
              },
              axisLabel: {
                rotate: dateArr.length > 15 ? 45 : 0,
              }
            }
          ],
          yAxis: [
            {
              type: 'value',
              name: '发电量预计发电量对比(kWh)',
              nameLocation:'middle',
              nameGap: 80,
              position: 'left',
              axisLine: {
                show: false,
              },
              axisLabel: {
                formatter: '{value} kWh'
              },
              axisTick: {
                show: false
              }
            }
          ],
          series: [
            {
              name: '实际发电量',
              type: 'bar',
              data: realityArr,
            },
            {
              name: '预测发电量',
              type: 'line',
              data: predictArr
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

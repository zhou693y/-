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
          :format="dateFormat"
          value-format="yyyy-MM-dd"
          v-model="dates"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :clearable="false"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="设备类型：">
        <el-select v-model="searchForm.deviceType" @change="changeDeviceType">
          <el-option label="集中式逆变器" value="0"></el-option>
          <el-option label="电表" value="4"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="设备：">
        <el-select v-model="searchForm.deviceName" multiple collapse-tags placeholder="请选择">
          <el-option value="01号逆变器" label="01号逆变器" v-if="searchForm.deviceType=='0'"></el-option>
          <el-option value="02号逆变器" label="02号逆变器" v-if="searchForm.deviceType=='0'"></el-option>
          <el-option value="01号电表" label="01号电表" v-if="searchForm.deviceType=='4'"></el-option>
          <el-option value="02号电表" label="02号电表" v-if="searchForm.deviceType=='4'"></el-option>
        </el-select>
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
      <el-table-column prop="deviceName" label="设备名称"></el-table-column>
      <el-table-column prop="powerDate" label="发电日期"></el-table-column>
      <el-table-column prop="kwh" label="发电量(kWh)"></el-table-column>
    </el-table>
  </div>
</template>

<script>
  import {getDeviceKWhPage} from '@/api/DataAnalysis/dataAnalysis'
  import {getCurrentDate, getCurrentMonthFirstDay,compareGTOneMonth} from '@/utils/date'

  export default {
    name: "DeviceKWhStatistic",
    data() {
      return {
        searchForm: {
          type: "0",
          deviceType: "0",
          deviceName: ["01号逆变器", "02号逆变器"],
        },
        dateFormat: "yyyy-MM-dd",
        loading: false,
        dataList: [],
        myCharts: null,
        dates: [getCurrentMonthFirstDay(), getCurrentDate()],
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

      changeDeviceType() {
        this.searchForm.deviceName = [];
      },

      getDataList() {
        this.searchForm.start = "";
        this.searchForm.end = "";
        if (!!this.dates && this.dates.length > 0) {
          this.searchForm.start = this.dates[0];
          this.searchForm.end = this.dates[1];
          if(this.searchForm.type == "0" && compareGTOneMonth(this.dates[0],this.dates[1])){
            this.$message.error("选择时间不能超过一个月");
            return;
          }
        }
        if(this.searchForm.deviceName.length == 0){
          this.$message.error("请选择设备");
          return;
        }
        this.loading = true;
        this.showEcharts = false;
        this.dataList = [];
        getDeviceKWhPage(this.searchForm).then(data => {
          this.loading = false;
          if (data.successful && !!data.resultValue) {
            if(data.resultValue.length > 0){
              this.showEcharts = true;
              this.setEchartsOption(data.resultValue);
            }
          } else {
            this.$message.error(data.resultHint);
          }
        })
      },

      setEchartsOption(list) {
        let dateArr = [];
        let deviceArr = [];
        let seriesArr = [];
        list.forEach((item, index) => {
          let kwhArr = [];
          item.date.forEach(it => {
            if (index == 0) {
              if (this.searchForm.type == "0") {
                dateArr.push(it.powerDateDay);
              } else {
                dateArr.push(it.powerDateMonth);
              }
            }

            let t = {};
            t.deviceName = item.deviceName;
            t.kwh = it.kwh;
            if (this.searchForm.type == "0") {
              t.powerDate = it.powerDateDay
            } else {
              t.powerDate = it.powerDateMonth;
            }
            this.dataList.push(t);

            kwhArr.push(it.kwh);
          })
          deviceArr.push(item.deviceName);
          let series = {
            name: item.deviceName,
            type: 'line',
            data: kwhArr,
            smooth: true,
            symbol: "circle"
          }
          seriesArr.push(series);
        })
        let option = {
          title: {
            left: 'center',
            text: "设备发电量",
          },
          grid: {
            left: '7%',
            right: '5%'
          },
          tooltip: {
            trigger: 'axis',
            axisPointer: {
              type: 'line'
            }
          },
          legend: {
            data: deviceArr,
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
              name: '设备发电量(kWh)',
              nameLocation: 'middle',
              nameGap: 60,
              position: 'left',
              splitLine: {
                show: false
              },
              axisLine: {
                show: false,
              },
              axisLabel: {
                formatter: '{value} M'
              },
              axisTick: {
                show: false
              }
            }
          ],
          series: seriesArr
        };
        this.myCharts.clear();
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

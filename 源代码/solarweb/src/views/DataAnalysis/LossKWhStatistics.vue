<template>
  <div>
    <el-form ref="searchForm" :inline="true" :model="searchForm">
      <el-form-item label="损失类型：">
        <el-select v-model="searchForm.lossType">
          <el-option label="请选择" value=""></el-option>
          <el-option label="集中式逆变器" :value="0"></el-option>
          <el-option label="直流汇流箱" :value="1"></el-option>
          <el-option label="直流汇流柜" :value="2"></el-option>
          <!--<el-option label="气象站" :value="3"></el-option>-->
          <el-option label="电表" :value="4"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="日期：">
        <el-date-picker
          type="daterange"
          v-model="dates"
          value-format="yyyy-MM-dd"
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

    <div class="echarts_bg">
      <el-row v-show="showType === 1">
        <el-col :span="14">
          <div class="echarts" ref="echarts1"></div>
        </el-col>
        <el-col :span="10">
          <div class="echarts" ref="echarts2"></div>
        </el-col>
      </el-row>
      <div class="echarts" ref="echarts" v-show="showType === 0"></div>
    </div>
    <el-table v-loading="loading" :data="dataList" border stripe>
      <el-table-column type="index" label="#"></el-table-column>
      <el-table-column prop="lossType" label="损失类型" v-if="showType===1">
        <template slot-scope="scope">
          <span>
            {{
              scope.row.lossType == "0"
                ? "集中式逆变器"
                : scope.row.lossType == "1"
                ? "直流汇流箱"
                : scope.row.lossType == "2"
                ? "直流汇流柜"
                : scope.row.lossType == "3"
                ? "气象站"
                : scope.row.lossType == "4"
                ? "电表"
                :""
            }}
          </span>
        </template>
      </el-table-column>
      <el-table-column prop="lossDate" label="日期" v-if="showType!==1">
        <template slot-scope="scope">
          <span>
            {{scope.row.lossDate}}
          </span>
        </template>
      </el-table-column>
      <el-table-column prop="lossKwh" label="发电量(kWh)"></el-table-column>
    </el-table>
  </div>
</template>

<script>
  import {getLossKWhPage} from '@/api/DataAnalysis/dataAnalysis'
  import {getCurrentDate, getCurrentMonthFirstDay, compareGTOneMonth,sortByLossDateAsc} from '@/utils/date'

  export default {
    name: "LossKWhStatistics",
    data() {
      return {
        searchForm: {},
        loading: false,
        dataList: [],
        dates: [getCurrentMonthFirstDay(), getCurrentDate()],
        myCharts: null,
        myCharts1: null,
        myCharts2: null,
        showType: 1,
        deviceTypeArr: ["集中式逆变器", "直流汇流箱", "直流汇流柜", "电表"],
        echarts: require("echarts")
      }
    },
    mounted() {
      this.initECharts();
      this.getDataList();
    },
    updated(){
      this.myCharts.resize();
    },
    methods: {
      initECharts() {
        let echarts = require("echarts");
        this.myCharts = echarts.init(this.$refs["echarts"]);
        this.myCharts1 = echarts.init(this.$refs["echarts1"]);
        this.myCharts2 = echarts.init(this.$refs["echarts2"]);
      },

      getDataList() {
        this.searchForm.start = "";
        this.searchForm.end = "";
        if (!!this.dates && this.dates.length > 0) {
          this.searchForm.start = this.dates[0];
          this.searchForm.end = this.dates[1];
          if (compareGTOneMonth(this.dates[0], this.dates[1])) {
            this.$message.error("选择时间不能超过一个月");
            return;
          }
        }
        this.loading = true;
        getLossKWhPage(this.searchForm).then(data => {
          this.loading = false;
          if (data.successful && !!data.resultValue) {
            this.showType = data.resultValue.haveType;
            if (this.showType == 1) {
              this.dataList = data.resultValue.nonTypeList;
            } else {
              this.dataList = data.resultValue.typeList.sort(sortByLossDateAsc);
            }
            if(this.dataList.length > 0){
              this.setEchartsOption(this.dataList);
            }else {
              this.showType = -1;
            }
          } else {
            this.$message.error(data.resultHint);
          }
        })
      },

      setEchartsOption(list) {
        let dateArr = [];
        let kwhArr = [];
        let deviceRatioArr = [];
        if (this.showType == 1) {
          list.forEach(item => {
            kwhArr = [0, 0, 0];
            kwhArr.push(item.lossKwh);
            deviceRatioArr = [{value: 0, name: '集中式逆变器'}, {value: 0, name: '直流汇流箱'}, 
              {value: 0, name: '直流汇流柜'},{value: item.lossKwh, name: '电表'}]
          })
          let option1 = {
            title: {
              left: 'center',
              text: "损失发电量按类型汇总",
            },
            tooltip: {
              trigger: 'axis',
              axisPointer: {            // 坐标轴指示器，坐标轴触发有效
                type: 'line'        // 默认为直线，可选为：'line' | 'shadow'
              }
            },
            color: ['#87D6C6'],
            grid: {
              left: '5%',
              right: '4%',
              bottom: '3%',
              containLabel: true
            },
            legend: {
              data: ['损失发电量(kWh)'],
            },
            xAxis: [
              {
                type: 'category',
                data: this.deviceTypeArr,
                axisTick: {
                  alignWithLabel: true
                }
              }
            ],
            yAxis: [
              {
                type: 'value',
                name: '损失发电量(kWh)',
                nameLocation: 'middle',
                nameGap: 50,
                position: 'left',
                axisLine: {
                  show: false,
                },
                axisLabel: {
                  formatter: '{value}'
                },
                axisTick: {
                  show: false
                }
              }
            ],
            series: [
              {
                name: '损失发电量',
                type: 'bar',
                data: kwhArr
              }
            ]
          };
          let option2 = {
            title: {
              text: '损失发电量按类型占比',
              left: 'center'
            },
            tooltip: {
              trigger: 'item'
            },
            series: [
              {
                name: '损失发电量',
                type: 'pie',
                radius: ['40%', '70%'],
                label: {
                  show: true,
                  position: 'outside',
                  formatter: '{b}: {d}%'
                },
                data: deviceRatioArr
              }
            ]
          };
          this.myCharts1.setOption(option1);
          this.myCharts2.setOption(option2);
        } else {
          list.forEach(item => {
            dateArr.push(item.lossDate);
            kwhArr.push(item.lossKwh);
          })
          let option = {
            title: {
              left: 'center',
              text: "损失发电量按日期汇总",
            },
            tooltip: {
              trigger: 'axis',
              axisPointer: {            // 坐标轴指示器，坐标轴触发有效
                type: 'line'        // 默认为直线，可选为：'line' | 'shadow'
              }
            },
            color: ['#87D6C6'],
            grid: {
              left: '5%',
              right: '4%',
              bottom: '3%',
              containLabel: true
            },
            /*legend: {
              data: ['损失发电量(kWh)'],
            },*/
            xAxis: [
              {
                type: 'category',
                data: dateArr,
                axisTick: {
                  alignWithLabel: true
                }
              }
            ],
            yAxis: [
              {
                type: 'value',
                name: '损失发电量(kWh)',
                nameLocation: 'middle',
                nameGap: 50,
                position: 'left',
                axisLine: {
                  show: false,
                },
                axisLabel: {
                  formatter: '{value} k'
                },
                axisTick: {
                  show: false
                }
              }
            ],
            series: [
              {
                name: '损失发电量',
                type: 'bar',
                barWidth: '60%',
                data: kwhArr
              }
            ]
          };
          this.myCharts.setOption(option);
        }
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

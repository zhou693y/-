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
          start-placeholder="开始时间"
          end-placeholder="结束时间"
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
    
    <el-table v-loading="loading" :data="tableContent" border stripe>
      <el-table-column type="index" label="#"></el-table-column>
      <el-table-column
        v-for="(item, index) in tableHead"
        :key="index"
        :label="item.headerName"
        align="center"
      >
        <template slot-scope="scope">{{scope.row[index]}}</template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script>
  import {getBoxDiscretePage} from '@/api/DataAnalysis/dataAnalysis'
  import {getCurrentDate, getCurrentMonthFirstDay, compareGTOneMonth,sortByDateAsc,sortByNameAsc} from '@/utils/date'

  export default {
    name: "ConvergenceBoxDiscreteRate",
    data() {
      return {
        searchForm: {},
        loading: false,
        dataList: [],
        dates: [getCurrentMonthFirstDay(), getCurrentDate()],
        myCharts: null,
        tableHead:[],
        tableContent:[[],[],[],[],[]],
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
        if (!!this.dates && this.dates.length > 0) {
          this.searchForm.start = this.dates[0];
          this.searchForm.end = this.dates[1];
          if (compareGTOneMonth(this.dates[0], this.dates[1])) {
            this.$message.error("选择时间不能超过一个月");
            return;
          }
        }
        this.loading = true;
        this.showEcharts = false;
        this.tableHead = [];
        this.tableContent = [[],[],[],[],[]];
        getBoxDiscretePage(this.searchForm).then(data => {
          this.loading = false;
          if (data.successful && !!data.resultValue) {
            this.dataList = data.resultValue.sort(sortByDateAsc);
            let it = {
              headerName:"汇流箱名称",
            };
            this.tableHead.push(it);
            
            this.dataList.forEach(item => {
              it = {}
              it.headerName = item.time;
              this.tableHead.push(it);
              item.dataList = item.dataList.sort(sortByNameAsc);
            })
            for (let i = 0; i < this.tableContent.length; i++) {
              this.tableContent[i][0] = '0' + (i+1) + '号汇流箱';
              for (let j = 0; j < this.dataList.length; j++) {
                this.tableContent[i][j+1] = this.dataList[j].dataList[i].standardDeviation;
              }
            }
            this.showEcharts = true;
            this.setEchartsOption(this.dataList);
          } else {
            this.tableContent = [];
          }
        })
      },

      setEchartsOption(list) {
        let dateArr = [];
        let kwhArr = [];
        list.forEach(item => {
          dateArr.push(item.time);
          item.dataList.forEach(it => {
            let kArr = [];
            kArr.push(item.time, it.kwh, it.combinerBox);
            kwhArr.push(kArr);
          })
        })
        let option = {
          color: ['#87D6C6', 'red'],
          grid: {
            left: '5%',
            right: '5%'
          },
          tooltip: {
            formatter: function (params) {
              return '日期： ' + params.value[0] + '<br/>'
                + '发电量： ' + params.value[1] + '<br/>'
                + '汇流箱名称： ' + params.value[2];
            }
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
              name: '日发电量(kWh)',
              axisLine: {
                show: false,
              },
              axisTick: {
                show: false
              }
            }
          ],
          series: {
            data:kwhArr,
            type:'scatter'
          }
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

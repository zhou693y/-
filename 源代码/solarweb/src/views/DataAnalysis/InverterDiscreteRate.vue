<template>
  <div>
    <el-form ref="searchForm" :inline="true" :model="searchForm">
      <el-form-item label="日期：">
        <el-date-picker
          type="date"
          v-model="searchForm.time"
          value-format="yyyy-MM-dd"
          :clearable="false"
        ></el-date-picker>
      </el-form-item>
      <el-form-item class="fl_r">
        <el-button type="primary" @click="getDataList" icon="el-icon-search">
          查询
        </el-button>
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" :data="dataList" border stripe>
      <el-table-column prop="averageKWh" label="平均发电量(kWh)"></el-table-column>
      <el-table-column prop="averagePowerRatio" label="平均发电效率(%)"></el-table-column>
      <el-table-column prop="standardDeviation" label="离散率(%)"></el-table-column>
      <el-table-column prop="irradiance" label="当日辐照(W/㎡)"></el-table-column>
      <el-table-column prop="allKWh" label="总发电量(kWh)"></el-table-column>
    </el-table>
    <el-divider></el-divider>
    <el-table v-loading="loading" :data="detailList" border stripe>
      <el-table-column type="index" label="#"></el-table-column>
      <el-table-column prop="inverter" label="逆变器名称"></el-table-column>
      <el-table-column prop="kwh" label="发电量（kWh）"></el-table-column>
      <el-table-column prop="powerRatio" label="发电效率(%)"></el-table-column>
      <el-table-column prop="powerDate" label="日期"></el-table-column>
    </el-table>
  </div>
</template>

<script>
  import {getInverterDiscretePage} from '@/api/DataAnalysis/dataAnalysis'
  import {getCurrentDate} from '@/utils/date'

  export default {
    name: "InverterDiscreteRate",
    data() {
      return {
        searchForm: {
          time: getCurrentDate()
        },
        loading: false,
        dataList: [],
        detailList: []
      }
    },
    mounted() {
      this.getDataList();
    },
    methods: {
      getDataList() {
        this.loading = true;
        this.dataList = [];
        this.detailList = [];
        getInverterDiscretePage(this.searchForm).then(data => {
          this.loading = false;
          if (data.successful && !!data.resultValue) {
            this.dataList.push(data.resultValue);
            this.detailList = data.resultValue.kwhInverter;
          } else {
            this.$message.error(data.resultHint);
          }
        })
      }
    }
  }
</script>

<style scoped>

</style>

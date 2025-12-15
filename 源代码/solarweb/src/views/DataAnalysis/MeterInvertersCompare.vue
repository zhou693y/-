<template>
  <div>
    <el-form ref="searchForm" :inline="true" :model="searchForm">
      <el-form-item label="日期：">
        <el-date-picker
          type="date"
          v-model="searchForm.checkDate"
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
      <el-table-column type="index" label="#"></el-table-column>
      <el-table-column prop="ammeterName" label="所属电表"></el-table-column>
      <el-table-column prop="ammeter" label="电表发电量"></el-table-column>
      <el-table-column prop="inverter" label="逆变器发电量"></el-table-column>
    </el-table>
  </div>
</template>

<script>
  import {getMeterInverterPage} from '@/api/DataAnalysis/dataAnalysis'
  import {getCurrentDate} from '@/utils/date'

  export default {
    name: "MeterInvertersCompare",
    data() {
      return {
        searchForm: {
          checkDate:getCurrentDate()
        },
        loading: false,
        dataList: [],
      }
    },
    mounted() {
      this.getDataList();
    },
    methods: {
      getDataList() {
        this.loading = true;
        getMeterInverterPage(this.searchForm).then(data => {
          if (data.successful) {
            this.dataList = data.resultValue;
            this.loading = false;
          } else {
            this.loading = false;
            this.$message.error(data.resultHint);
          }
        })
      }
    }
  }
</script>

<style scoped>

</style>

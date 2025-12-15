<template>
  <div>
    <el-form ref="searchForm" :inline="true" :model="searchForm">
      <el-form-item label="异常类型：">
        <el-select v-model="searchForm.errorType" clearable>
          <el-option label="集中式逆变器" :value="0"></el-option>
          <el-option label="直流汇流箱" :value="1"></el-option>
          <el-option label="直流汇流柜" :value="2"></el-option>
          <el-option label="电表" :value="4"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="异常级别：">
        <el-select v-model="searchForm.errorLevel" clearable>
          <el-option label="一般" value="0"></el-option>
          <el-option label="较重" value="1"></el-option>
          <el-option label="严重" value="2"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="发生时间：">
        <el-date-picker
          type="datetimerange"
          v-model="dates"
          format="yyyy-MM-dd HH:mm:ss"
          value-format="yyyy-MM-dd HH:mm:ss"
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

    <el-table v-loading="loading" :data="dataList" border stripe>
      <el-table-column type="index" label="#"></el-table-column>
      <el-table-column prop="deviceType" label="异常类型" width="150">
        <template slot-scope="scope">
          <span>
            {{
              scope.row.deviceType == "0"
                ? "集中式逆变器"
                : scope.row.deviceType == "1"
                ? "直流汇流箱"
                : scope.row.deviceType == "2"
                ? "直流汇流柜"
                : scope.row.deviceType == "4"
                ? "电表"
                :""
            }}
          </span>
        </template>
      </el-table-column>
      <el-table-column prop="faultLevel" label="异常级别" width="150">
        <template slot-scope="scope">
          <span>
            {{
              scope.row.faultLevel == "0"
                ? "一般"
                : scope.row.faultLevel == "1"
                ? "较重"
                : scope.row.faultLevel == "2"
                ? "严重"
                :""
            }}
          </span>
        </template>
      </el-table-column>
      <el-table-column prop="deviceName" label="异常设备" width="150"></el-table-column>
      <el-table-column prop="faultDesc" label="异常描述"></el-table-column>
      <el-table-column prop="faultTime" label="发生时间" width="300"></el-table-column>
    </el-table>

    <pager
      :pageIndex.sync="searchForm.page"
      :pageSize.sync="searchForm.limit"
      :totalItemCount="searchForm.total"
      @change="getDataList"
    ></pager>
  </div>
</template>

<script>
  import Pager from "@/components/Pager";
  import {getExceptionPage} from '@/api/DataSearch/dataSearch'
  import {getCurrentTimeZone,getCurrentTime} from '@/utils/date'
  
  export default {
    name: "Exception",
    components: {
      Pager
    },
    data(){
      return{
        searchForm:{
          page: 1,
          limit: 10,
          total: 0,
        },
        loading:false,
        dataList:[],
        dates:[getCurrentTimeZone(),getCurrentTime()]
      }
    },
    mounted() {
      this.getDataList();
      
    },
    methods:{
      getDataList(){
        this.loading = true;
        this.searchForm.start = "";
        this.searchForm.end = "";
        if(!!this.dates && this.dates.length > 0){
          this.searchForm.start = this.dates[0];
          this.searchForm.end = this.dates[1];
        }
        getExceptionPage(this.searchForm).then(data => {
          if (data.successful) {
            this.dataList = data.resultValue.list;
            this.searchForm.limit = data.resultValue.limit;
            this.searchForm.total = data.resultValue.total;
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

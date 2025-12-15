<template>
  <div v-if="showDiv">
    <div :span="24" v-for="(item ,key) in resDate" >
      <el-tag  style="font-weight: bold;font-size: 15px;margin-top: 12px;">{{key}}</el-tag>
      <el-table  :data="item" v-loading="loading" border stripe>
        <el-table-column type="index" label="#"></el-table-column>
        <el-table-column prop="name" label="汇流箱名称"></el-table-column>
        <el-table-column prop="createTime" label="创建时间"></el-table-column>
        <el-table-column prop="combinerBoxIns" label="汇流箱输入值">
          <template slot-scope="scope">
            {{scope.row.combinerBoxIns.join(',')}}
          </template>
        </el-table-column>
        <el-table-column prop="combinerBox" label="汇流箱输出值"></el-table-column>
      </el-table>
    </div>
  </div>
</template>
<script>
import { getCombinerBoxData } from "@/api/DataMonitoring/Monitor";
export default {
  data() {
    return {
      loading: false,
      showDiv:false,
      dialogWidth: "40%",
      resDate: [],
    };
  },
  mounted() {
    this.getCombinerBoxData();
    window.onresize = () => {
      return (() => {
        this.setDialogWidth();
      })();
    };
  },
  methods: {
    setDialogWidth() {
      var val = document.body.clientWidth;
      const def = 1200; // 默认宽度
      if (val > def) {
        this.dialogWidth = "40%";
      } else {
        this.dialogWidth = "500px";
      }
    },
    
    
    // 加载列表数据
    getCombinerBoxData() {
      getCombinerBoxData().then(data => {
        if (data.successful) {
          this.resDate = data.resultValue;
          this.showDiv = true
          this.loading = false;
        } else {
          this.showDiv = false
          this.loading = false;
          this.$message.error(data.resultHint);
        }
      });
      
    },
   
    
    
  },
};
</script>
<style >

</style>



<template>
  <div>
    <el-table  :data="resDate" v-loading="loading" border stripe>
      <el-table-column type="index" label="#"></el-table-column>
      <el-table-column prop="name" label="电表名称"></el-table-column>
      <el-table-column prop="createTime" label="采集时间"></el-table-column>
      <el-table-column prop="dailyPower" label="电表读数(KWH)"></el-table-column>
    </el-table>
  </div>
</template>
<script>
import { getMeterData } from "@/api/DataMonitoring/Monitor";
export default {
  data() {
    return {
      loading: false,
      dialogWidth: "40%",
      resDate: [],
    };
  },
  mounted() {
    this.getMeterData();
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
    getMeterData() {
      getMeterData().then(data => {
        if (data.successful) {
          this.resDate = data.resultValue;
          this.loading = false;
        } else {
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



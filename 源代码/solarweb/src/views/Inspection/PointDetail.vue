<template>
  <el-dialog :title="title" :append-to-body="true" :visible.sync="dialogDetail" :width="dialogWidth" center>

    <!-- 巡检点详情-->
    <div v-if="dialogDetail">
      <el-form v-if="detail">
        <el-col :span="12">
          <el-form-item label="巡检点名称：">
            <span>{{ detail.name }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="巡检点设备：">
            <span v-for="(item,i) in detail.deviceList" :key="i">{{ item.name }}
              <el-divider direction="vertical" v-if="i+1<detail.deviceList.length"></el-divider>
            </span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="所属巡检项目：">
            <span>{{ detail.projectName }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="备注：">
            <span>{{ detail.memo }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-divider><i class="iconfont icon-xiangmu1"></i></el-divider>
        </el-col>
        <el-form-item label="所属巡检内容及事项：">
          <el-table :data="detail.itemList" empty-text="暂无所属巡检内容及事项" border stripe>
            <el-table-column prop="content" label="巡检内容" ></el-table-column>
            <el-table-column prop="item" label="巡检事项"></el-table-column>
            
          </el-table>
        </el-form-item>
      </el-form>
    </div>

   

  </el-dialog>


</template>
<script>
import { getInfo} from "@/api/Inspection/InspectionPoint";


export default {
  name: "PointDetail",
  data() {
    return {
      dialogDetail: false,
      title:"",
      detail: {},
      dialogWidth: "60%",
    }
  },

  mounted() {
    window.onresize = () => {
      return (() => {
        this.setDialogWidth();
      })();
    };
  },

  methods: {
    setDialogWidth() {
      var val = document.body.clientWidth;
      const def = 1000; // 默认宽度
      if (val > def) {
        this.dialogWidth = "60%";
      } else {
        this.dialogWidth = "600px";
      }
    },

    

    //显示详情弹出框
    showDialog(id,name) {
      if (id) {
        this.title = name + "-" + "巡检点详情";
        this.id = id;
      } 
      this.loadData(id);
      this.dialogDetail = true;
      
    },

    //加载详情数据
    loadData(id) {
      getInfo(id).then(data => {
        if (data.successful) {
          this.detail = data.resultValue;
        } else {
          this.$message.error(data.resultHint);
        }
      });
    },

  }


}
</script>

<style scoped>

</style>

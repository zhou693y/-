<template>
  <el-dialog title="故障工单详情" :append-to-body="true" :visible.sync="dialogDetail" :width="dialogWidth" center>

    <!-- 故障工单详情-->
    <div v-if="dialogDetail">
      <el-form v-if="detail">
        <el-col :span="12">
          <el-form-item label="工单标题：">
            <span>{{ detail.title }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="工单处理人：">
            <span v-for="(item,i) in detail.operateUserNames" :key="i">{{ item }}
              <el-divider direction="vertical" v-if="i+1<detail.operateUserNames.length"></el-divider>
            </span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="设备类型：">
            <span v-if="detail.deviceType==0">集中式逆变器</span>
            <span v-if="detail.deviceType==1">直流汇流箱</span>
            <span v-if="detail.deviceType==2">直流汇流柜</span>
            <span v-if="detail.deviceType==3">气象站</span>
			      <span v-if="detail.deviceType==4">电表</span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="故障设备：">
            <span v-for="(item,i) in detail.deviceNames" :key="i">{{ item }}
              <el-divider direction="vertical" v-if="i+1<detail.deviceNames.length"></el-divider>
            </span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="故障开始时间：">
            <span>{{ detail.exceptionTime }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="预计恢复时间：">
            <span>{{ detail.forecastTime }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="工单来源：">
            <span v-if="detail.type==0">自动生成</span>
            <span v-if="detail.type==1">手动生成</span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="提报人员：">
            <span>{{ detail.userName }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="工单状态：">
            <el-tag v-if="detail.status === 1" type="primary" effect="plain">新建</el-tag>
            <el-tag v-if="detail.status === 2" type="danger" effect="plain">处理中</el-tag>
            <el-tag v-if="detail.status === 3" type="warning" effect="plain">已解决</el-tag>
            <el-tag v-if="detail.status === 4" type="info" effect="plain">关闭</el-tag>
            
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="故障现象：">
            <span>{{ detail.orderDesc }}</span>
          </el-form-item>
        </el-col>
        
        <el-col :span="24">
          <el-divider><i class="iconfont icon-xiangmu1"></i></el-divider>
        </el-col>
        <el-form-item label="故障处理记录：">
          <el-table :data="detail.historyList" empty-text="暂无故障处理记录" border stripe>
            <el-table-column prop="handleDesc" label="工单最新处理措施" ></el-table-column>
            <el-table-column prop="handleMethod" label="处理方法">
              <template slot-scope="scope">
                <span>
                  {{
                    scope.row.handleMethod == "1"
                      ? "维护"
                      : scope.row.handleMethod == "2"
                      ? "更换设备"
                      : scope.row.handleMethod == "3"
                      ? "其他"
                      :""
                  }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="orderStatus" label="工单状态" >
              <template slot-scope="scope">
                <el-tag v-if="scope.row.orderStatus == '2'" type="danger" effect="plain">处理中</el-tag>
                <el-tag v-if="scope.row.orderStatus == '3'" type="warning" effect="plain">已解决</el-tag>
                <el-tag v-if="scope.row.orderStatus == '4'" type="info" effect="plain">关闭</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="userName" label="处理人"></el-table-column>
            <el-table-column prop="handleTime" label="处理时间"></el-table-column>
          </el-table>
        </el-form-item>
      </el-form>
    </div>

   

  </el-dialog>


</template>
<script>
import { getDetail} from "@/api/Inspection/Inspection";


export default {
  name: "OrderDetail",
  data() {
    return {
      dialogDetail: false,
      detail: {},
      projectId: '',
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
    showDialog(id) {
      this.loadData(id);
      this.dialogDetail = true;
    },

    //加载详情数据
    loadData(id) {
      getDetail(id).then(data => {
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

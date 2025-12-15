<template>
  <div>
    <el-form ref="form" :inline="true" :model="form">
      <el-form-item label="巡检计划名称：">
        <el-input v-model="form.planName" maxlength="20"></el-input>
      </el-form-item>
      <el-form-item label="日期范围：">
        <el-date-picker v-model="form.beginDate" type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="起始时间">
        </el-date-picker>
        -
        <el-date-picker v-model="form.endDate" type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="结束时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item class="fl_r">
        <el-button type="primary" @click="getInspectionPlanData(0)" icon="el-icon-search">查询</el-button>
        <el-button type="primary" @click="toAddOrEdit()" icon="el-icon-plus">新增巡检计划</el-button>
      </el-form-item>
    </el-form>
    <el-table v-loading="loading" :data="inspectionPlanData.list" border stripe>
      <el-table-column prop="name" label="巡检计划名称"> </el-table-column>
      <el-table-column prop="beginDate" label="巡检开始日期"> </el-table-column>
      <el-table-column prop="endDate" label="巡检结束日期"> </el-table-column>
      <el-table-column fixed="right" label="操作" width="150">
        <template slot-scope="scope">
          <el-button type="text" size="small" @click="toAddOrEdit(scope.row.id)">编辑</el-button>
          <el-button type="text" size="small" @click="detail(scope.row.id,scope.row.name)">详情</el-button>
          <el-button type="text" size="small" @click="del(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 页尾 -->
    <pager :pageIndex.sync="form.page" :pageSize.sync="form.limit" :totalItemCount="form.total" @change="getInspectionPlanData"></pager>
    <AddPlan ref="AddPlan" @close="getInspectionPlanData"></AddPlan>
    <PlanDetail ref="PlanDetail" @close="getInspectionPlanData"></PlanDetail>
 
    
  </div>
</template>
<script>
import Pager from "@/components/Pager";
import AddPlan from "./AddPlan"
import PlanDetail from "./PlanDetail"
import { pageByParam,del} from "@/api/Inspection/InspectionPlan";
export default {
  components: {
    Pager,
    AddPlan,
    PlanDetail
    
  },
  data() {
    return {
      form: {
        planName:"",
        beginDate:"",
        endDate:"",
        page: 1,
        limit: 10,
        total: 0,
      
      },
      inspectionPlanData: {},
      loading: true,
      dialogWidth: "40%",
      
    };
  },
  mounted() {
    this.getInspectionPlanData();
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
    getInspectionPlanData(searchType) {
      if (searchType == 0) {
        this.form.page = 1;
      }
      
      pageByParam(this.form).then(data => {
        if (data.successful) {
          this.inspectionPlanData = data.resultValue;
          if (this.inspectionPlanData.list.length == 0) {
            this.form.page = 1;
          } else {
            this.form.page = Number(data.resultValue.page);
          }
          this.form.limit = Number(data.resultValue.limit);
          this.form.total = Number(data.resultValue.total);
          this.loading = false;
        } else {
          this.loading = false;
          this.$message.error(data.resultHint);
        }
      });
      
    },
   
    // 添加或修改巡检计划信息
    toAddOrEdit(id) {
      this.$refs.AddPlan.showDialog(id);
    },
    
    detail(id,name){
      this.$refs.PlanDetail.showDialog(id,name);
    },
    //删除
    del(id) {
      this.$confirm("确认删除吗", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      })
        .then(() => {
          del(id).then((data) => {
            if (data.successful) {
              this.$message({
                type: "success",
                message: "删除成功!",
              });
              this.getInspectionPointData();
            } else {
              this.$message.error(data.resultHint);
            }
          });
        })
        .catch(() => {
          this.$message({
            type: "info",
            message: "已取消删除",
          });
        });
    },
    
   
    
  },
};
</script>
<style scoped>
.el-dialog .el-input,
.el-dialog .el-select {
  width: 300px;
}

.el-dropdown-link {
  cursor: pointer;
  color: #409eff;
  font-size: 12px;
}
</style>



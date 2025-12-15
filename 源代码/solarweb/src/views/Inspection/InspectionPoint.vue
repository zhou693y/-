<template>
  <div>
    <el-form ref="form" :inline="true" :model="form">
      <el-form-item label="巡检项目：">
        <el-select v-model="form.project" placeholder="请选择" >
          <el-option label="请选择" value=""></el-option>
          <el-option
            v-for="item in projectArr"
            :key="item.id"
            :label="item.name"
            :value="item.id">
          </el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="巡检点名称：">
        <el-input v-model="form.pointName" maxlength="20"></el-input>
      </el-form-item>
      <el-form-item class="fl_r">
        <el-button type="primary" @click="getInspectionPointData(0)" icon="el-icon-search">查询</el-button>
        <el-button type="primary" @click="toAddOrEdit()" icon="el-icon-plus">新增巡检点</el-button>
      </el-form-item>
    </el-form>
    <el-table v-loading="loading" :data="inspectionPointData.list" border stripe>
      <el-table-column prop="name" label="巡检点名称"> </el-table-column>
      <el-table-column prop="projectName" label="所属巡检项目"> </el-table-column>
      
      <el-table-column fixed="right" label="操作" width="150">
        <template slot-scope="scope">
          <el-button type="text" size="small" @click="toAddOrEdit(scope.row.id,scope.row.name)">编辑</el-button>
          <el-button type="text" size="small" @click="detail(scope.row.id,scope.row.name)">详情</el-button>
          <el-button type="text" size="small" @click="del(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 页尾 -->
    <pager :pageIndex.sync="form.page" :pageSize.sync="form.limit" :totalItemCount="form.total" @change="getInspectionPointData"></pager>
    <AddPoint ref="AddPoint" @close="getInspectionPointData"></AddPoint>
    <PointDetail ref="PointDetail" @close="getInspectionPointData"></PointDetail>
 
    
  </div>
</template>
<script>
import Pager from "@/components/Pager";
import AddPoint from "./AddPoint"
import PointDetail from "./PointDetail"
import { pageByParam,del,getProjectList} from "@/api/Inspection/InspectionPoint";
export default {
  components: {
    Pager,
    AddPoint,
    PointDetail
  },
  data() {
    return {
      form: {
        project:"",
        pointName: "",
        page: 1,
        limit: 10,
        total: 0,
      
      },
      inspectionPointData: {},
      loading: true,
      dialogWidth: "40%",
      projectArr:[],
      
    };
  },
  mounted() {
    this.getInspectionPointData();
    this.getProjectList()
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
    getInspectionPointData(searchType) {
      if (searchType == 0) {
        this.form.page = 1;
      }
      
      pageByParam(this.form).then(data => {
        if (data.successful) {
          this.inspectionPointData = data.resultValue;
          if (this.inspectionPointData.list.length == 0) {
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
   
    // 添加或修改巡检点信息
    toAddOrEdit(id,name) {
      this.$refs.AddPoint.showDialog(id,name);
    },
    
    detail(id,name){
      this.$refs.PointDetail.showDialog(id,name);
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
    
    //获取巡检项目列表
    getProjectList(){
      getProjectList().then(data => {
        if (data.successful) {
          this.projectArr = data.resultValue;
        } else {
          this.$message.error("获取数据失败" + data.resultHint);
        }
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



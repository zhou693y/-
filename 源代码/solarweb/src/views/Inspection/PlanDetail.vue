<template>
  <el-dialog :title="title" :append-to-body="true" :visible.sync="dialogDetail" :width="dialogWidth" center>

    <!-- 巡检点详情-->
    <div v-if="dialogDetail">
      <el-form v-if="detail">
        <el-col :span="12">
          <el-form-item label="巡检计划名称：">
            <span>{{ detail.name }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="计划开始时间：">
            <span>{{ detail.beginDate }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="计划结束时间：">
            <span>{{ detail.endDate }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="巡检时长：">
            <span>{{ detail.duration }}天</span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="巡检间隔：">
            <span>{{ detail.intervals }}天</span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="巡检人员：">
            <span v-for="(item,i) in detail.userList" :key="i">{{ item.name }}
              <el-divider direction="vertical" v-if="i+1<detail.userList.length"></el-divider>
            </span>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="备注:">
            <span>{{ detail.memo }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-divider><i class="iconfont icon-xiangmu1"></i></el-divider>
        </el-col>
        <el-form-item>
          <el-table :data="this.tableData" :span-method="objectSpanMethod" border
                    style="width: 100%; margin-top: 20px">
            <el-table-column prop="name" label="巡检点" width="180">
            </el-table-column>
            <el-table-column prop='item' label="巡检事项">
            </el-table-column>
            <el-table-column prop="content" label="巡检内容">
            </el-table-column>
          </el-table>


        </el-form-item>
      </el-form>
    </div>


  </el-dialog>


</template>
<script>
  import {getView} from "@/api/Inspection/InspectionPlan";
  export default {
    name: "PlanDetail",
    data() {
      return {
        dialogDetail: false,
        title: "",
        id: "",
        detail: {},
        dialogWidth: "60%",
        tableData: [],
        indexInfoList:[],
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
      showDialog(id, name) {
        if (id) {
          this.title = name + "-" + "巡检计划详情";
          this.id = id;
        }
        this.loadData(id);
        this.dialogDetail = true;

      },

      //加载详情数据
      loadData(id) {
        getView(id).then(data => {
          if (data.successful) {
            this.detail = data.resultValue;
            this.detail.id = this.id;
            this.formatData(data.resultValue.pointList);
          } else {
            this.$message.error(data.resultHint);
          }
        });
      },

      formatData(data) {
        let arr = [];
        let firstIndex = 0;
        data.forEach(els => {
          arr.push({
            length: els.itemList.length,
            firstIndex: firstIndex,
          })
          firstIndex=els.itemList.length;
          els.itemList.forEach(item => {
            let dataItem = {};
            dataItem.id = els.id;
            dataItem.name = els.name;
            dataItem.item = item.item;
            dataItem.content = item.content;
            this.tableData.push(dataItem);
          })
        });
        this.indexInfoList=arr;
     
      },

      objectSpanMethod({ row, column, rowIndex, columnIndex }) {
        if (columnIndex === 0) {
          let index = this.indexInfoList.findIndex(item => {  //遍历数组
            return item.firstIndex === rowIndex
          })
          if (index > -1) {
            return {
              rowspan: this.indexInfoList[index].length,
              colspan: 1
            }
          } else {
            return {
              rowspan: 0,
              colspan: 0
            }
          }
        }
      }

    }


  }
</script>

<style scoped>
  .table-tr-border {
    border-right: 1px solid #EBEEF5;
    border-top: 1px solid #EBEEF5;
    border-left: 1px solid #EBEEF5;
    border-bottom: 1px solid #EBEEF5;
  }

  .el-table__header {
    border-right: 1px solid #EBEEF5;
    border-top: 1px solid #EBEEF5;
    border-left: 1px solid #EBEEF5;
    border-bottom: 1px solid #EBEEF5;
  }
</style>

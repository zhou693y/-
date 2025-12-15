<template>
  <div>
    <el-form ref="searchForm" :inline="true" :model="searchForm">
      <!--<el-form-item label="损失类型：">
        <el-select v-model="searchForm.lossType" clearable>
          <el-option label="逆变器" value="1"></el-option>
          <el-option label="汇流箱" value="2"></el-option>
          <el-option label="直流柜" value="3"></el-option>
          <el-option label="交流柜" value="4"></el-option>
          <el-option label="组件" value="5"></el-option>
          <el-option label="停电" value="6"></el-option>
          <el-option label="其他" value="7"></el-option>
          <el-option label="计划" value="8"></el-option>
        </el-select>
      </el-form-item>-->
      <el-form-item label="日期：">
        <el-date-picker
          type="daterange"
          v-model="dates"
          value-format="yyyy-MM-dd"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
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
      <el-table-column prop="lossType" label="损失类型" width="200">
        <template slot-scope="scope">
          <span>
            {{scope.row.lossType == "4" ? "电表":""}}
          </span>
        </template>
      </el-table-column>
      <el-table-column prop="lossDate" label="日期" width="200"></el-table-column>
      <el-table-column prop="lossKwh" label="损失发电量(kWh)" width="200"></el-table-column>
      <el-table-column prop="lossDescription" label="故障描述"></el-table-column>
      <el-table-column label="操作" width="150" align="center">
        <template slot-scope="scope">
          <el-button type="text" size="small" @click="edit(scope.row.id)">编辑</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pager
      :pageIndex.sync="searchForm.page"
      :pageSize.sync="searchForm.limit"
      :totalItemCount="searchForm.total"
      @change="getDataList"
    ></pager>

    <!--修改-->
    <el-dialog title="编辑" :append-to-body="true" :visible.sync="dialogShow" width="35%" center 
               :show-close="false" :close-on-click-modal="false" :close-on-press-escape="false">
      
      <el-form label-width="22%" ref="editForm" :model="editForm">
        
        <el-form-item label="损失类型：">
          <el-select v-model = "editForm.lossType" disabled>
            <el-option :value="4" label="电表"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="日期：">
          <el-input v-model="editForm.lossDate" disabled></el-input>
        </el-form-item>

        <el-form-item label="损失发电量：">
          <el-input v-model="editForm.lossKwh" disabled></el-input>
        </el-form-item>

        <el-form-item label="故障描述：" prop="lossDescription" :rules="[{ required: true, message: '请输入故障描述', trigger: 'blur' }]">
          <el-input type="textarea" v-model="editForm.lossDescription"></el-input>
        </el-form-item>
        
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="closeDialog">取 消</el-button>
        <el-button type="primary" @click="save">确 定</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
  import Pager from "@/components/Pager";
  import {getLossPage,getLossDetail,updateLoss} from '@/api/DataSearch/dataSearch'
  import {getCurrentDate,getCurrentMonthFirstDay} from '@/utils/date'

  export default {
    name: "LossSearch",
    components: {
      Pager
    },
    data() {
      return {
        searchForm: {
          page: 1,
          limit: 10,
          total: 0
        },
        loading: false,
        dataList: [],
        dates:[getCurrentMonthFirstDay(),getCurrentDate()],
        editForm:{},
        dialogShow:false
      }
    },
    mounted() {
      this.getDataList();
    },
    methods: {
      getDataList() {
        this.loading = true;
        this.searchForm.start = "";
        this.searchForm.end = "";
        if(!!this.dates && this.dates.length > 0){
          this.searchForm.start = this.dates[0];
          this.searchForm.end = this.dates[1];
        }
        getLossPage(this.searchForm).then(data => {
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
      },
      edit(id){
        this.dialogShow = true;
        getLossDetail(id).then(data => {
          if (data.successful) {
            this.editForm = data.resultValue;
          } else {
            this.$message.error(data.resultHint);
          }
        });
      },
      closeDialog(){
        this.$refs.editForm.resetFields();
        this.dialogShow = false;
        this.editForm = {}
      },
      save(){
        this.$refs.editForm.validate(valid => {
          if(valid){
            updateLoss(this.editForm).then(data => {
              if (data.successful) {
                this.$message.success("保存成功");
                this.closeDialog();
                this.getDataList();
              } else {
                this.$message.error(data.resultHint);
              }
            });
          }
        })
      }
    }
  }
</script>

<style scoped>
  .el-dialog .el-input,
  .el-dialog .el-select,
  .el-dialog .el-textarea{
    width: 400px;
  }

  .el-dropdown-link {
    cursor: pointer;
    color: #409eff;
    font-size: 12px;
  }
</style>

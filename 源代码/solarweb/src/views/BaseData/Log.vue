<template>
  <div>
    <el-form ref="form" :inline="true" :model="form">
      <el-form-item label="操作人姓名：">
        <el-input v-model="form.userName" maxlength="20"></el-input>
      </el-form-item>
      <el-form-item label="日期范围：">
        <el-date-picker v-model="form.startTime" type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="起始时间">
        </el-date-picker>
        -
        <el-date-picker v-model="form.endTime" type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="结束时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="getLogData(0)" icon="el-icon-search">查询</el-button>
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" 
              :data="logData.list" border stripe>
      <el-table-column type="index" label="#">
      </el-table-column>
      <el-table-column prop="user.name" label="用户名">
      </el-table-column>
      <el-table-column prop="user.trueName" label="操作人姓名">
      </el-table-column>
      <el-table-column prop="action" label="执行的操作">
      </el-table-column>
      <el-table-column prop="content" label="操作描述">
      </el-table-column>
      <el-table-column prop="submitTime" label="操作时间">
      </el-table-column>
      <el-table-column fixed="right" label="操作" width="150">
        <template slot-scope="scope">
          <el-button type="text" size="small" @click="detail(scope.row.id)">
            查看详情
          </el-button>
        </template>
      </el-table-column>
    </el-table>
    <!-- 页尾 -->
    <pager :pageIndex.sync="form.page" :pageSize.sync="form.limit"
           :totalItemCount="form.total" @change="getLogData"></pager>
    <!-- 日志详情 -->       
    <el-dialog
      title="日志详情"
      :append-to-body="true"
      :visible.sync="dialogDetail"
      :width="dialogWidth"
      center
    >
      <el-form label-position="left" size="small">
        <el-row>
          <el-col :span="12">
            <el-form-item label="用户名：">
              <span v-if="detailData.user">{{ detailData.user.name }}</span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="用户姓名：">
              <span v-if="detailData.user">{{ detailData.user.trueName }}</span>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="执行操作：">
              <span>{{ detailData.action }}</span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="操作时间：">
              <span>{{ detailData.submitTime }}</span>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item label="操作内容：">
              <span>{{ detailData.content}}</span>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-dialog>       
  </div>
</template>

<script>
import Pager from "@/components/Pager";
import {pageByParam ,getLog} from '@/api/Log/Log';
export default {
  components: {
    Pager,
  },
  data() {
    return {
      form: {
        page: 1,
        limit: 10,
        total: 0,
        user:'',
        userName:'',
        submitTime:'',
        action: '',
        content:''
        
      },
      logData: {},
      loading:true,
      dialogDetail: false,
      detailData: [],
      dialogWidth: "40%",
    }
  },
  mounted() {
    this.getLogData(0);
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
    // 获取操作日志列表
    getLogData(searchType) {
      if (searchType == 0) {
        this.form.page = 1;
      }
      pageByParam(this.form).then(data => {
        if (data.successful) {
          this.logData = data.resultValue;
          if (this.logData.list.length == 0) {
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
    
    // 详情
    detail(id) {
      this.dialogDetail = true;
      getLog(id).then((data) => {
        if (data.successful) {
          this.detailData = data.resultValue;
        }
      });
    },
  }
}
</script>

<style scoped>

</style>

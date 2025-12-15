<template>
  <div>
    <el-form ref="form" :inline="true" :model="form">
      <el-form-item label="厂商名称：">
        <el-input v-model="form.name" maxlength="20"></el-input>
      </el-form-item>
      <el-form-item label="联系人：">
        <el-input v-model="form.person" maxlength="20"></el-input>
      </el-form-item>
      
      <el-form-item>
        <el-button type="primary" @click="getFactoryData(0)" icon="el-icon-search">查询</el-button>
        <el-button
          type="primary"
          @click="addFactory()"
          icon="el-icon-plus"
          
        >
          新增设备厂商
        </el-button>
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" 
              :data="factoryData.list" border stripe>
      <el-table-column type="index" label="#">
      </el-table-column>
      <el-table-column prop="name" label="厂商名称">
      </el-table-column>
      <el-table-column prop="address" label="地址">
      </el-table-column>
     
      <el-table-column prop="person" label="联系人">
      </el-table-column>
      <el-table-column prop="personTel" label="联系人电话">
      </el-table-column>
      <el-table-column fixed="right" label="操作" width="150">
        <template slot-scope="scope">
          <el-button
                  type="text"
                  size="small"
                  @click="edit(scope.row.id)"
                  
                  >编辑</el-button
                >
          <el-divider direction="vertical"></el-divider>
          <el-dropdown trigger="click" size="small">
            <span class="el-dropdown-link"
              >更多<i class="el-icon-arrow-down el-icon--right"></i
            ></span>
            <el-dropdown-menu slot="dropdown">
             
              <el-dropdown-item>
                <el-button
                  type="text"
                  size="small"
                  @click="del(scope.row.id)"
                  
                  >删除</el-button
                >
              </el-dropdown-item>
             
            </el-dropdown-menu>
          </el-dropdown>
        </template>
      </el-table-column>
    </el-table>
    <!-- 页尾 -->
    <pager :pageIndex.sync="form.page" :pageSize.sync="form.limit"
           :totalItemCount="form.total" @change="getFactoryData"></pager>

            <!-- 新增、修改用户-->
    <el-dialog
      :title="editBtn ? '编辑设备厂商' : '新增设备厂商'"
      :append-to-body="true"
      :visible.sync="dialogFactory"
      :width="dialogWidth"
      center
      :show-close="false"
      :close-on-click-modal="false"
      :close-on-press-escape="false"
    >
      <el-form
        class="add_form"
        label-width="30%"
        ref="addForm"
        :rules="rules"
        :model="addData"
      >
        <el-form-item label="厂商名称：" prop="name">
          <el-input
            v-model="addData.name"
            maxlength="20"
           
          ></el-input>
        </el-form-item>
       
        <el-form-item v-if="!editBtn" label="联系人：" prop="person">
          <el-input
            v-model="addData.person"
            maxlength="20"
          ></el-input>
        </el-form-item>
        <el-form-item label="联系人电话：" prop="personTel">
          <el-input v-model="addData.personTel" maxlength="11"
            type="number"></el-input>
        </el-form-item>
        <el-form-item label="地址：" prop="address">
          <el-input
            v-model="addData.address"
            maxlength="100"
          ></el-input>
        </el-form-item>
        
       
        <el-form-item label="备注：" prop="memo">
          <el-input type="textarea" v-model="addData.memo" maxlength="200" ></el-input>
        </el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="closeDialog">取 消</el-button>
        <el-button type="primary" @click="add">确 定</el-button>
      </span>
    </el-dialog>

   
  </div>


</template>

<script>
import Pager from "@/components/Pager";
import { pageByParam, save, getFactory, delFactory } from "@/api/DeviceF/DeviceF";

export default {
  components: {
    Pager
  },
  data() {
    return {
      form: {
        page: 1,
        limit: 10,
        total: 0,
        user: "",
        userName: "",
        submitTime: "",
        action: "",
        content: ""
      },
      factoryData: {},
      addData: {},
      loading: true,
      dialogDetail: false,
      detailData: [],
      dialogFactory: false,
      dialogWidth: "40%",
      editBtn: false,
      dialogVisible: false,
      rules: {
        name: [
          { required: true, message: "请输入设备厂商名称", trigger: "blur" }
        ],
        personTel: [
         
          {
            pattern: /^1[0-9]{10}$/,
            message: "请输入正确的联系方式"
          }
        ]
      }
    };
  },
  mounted() {
    this.getFactoryData(0);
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
    //关闭弹框，取消表单验证
    closeDialog() {
      this.dialogFactory = false;
      this.$refs.addForm.resetFields();
    },

    // 获取设备厂商列表
    getFactoryData(searchType) {
      if (searchType == 0) {
        this.form.page = 1;
      }
      pageByParam(this.form).then(data => {
        if (data.successful) {
          this.factoryData = data.resultValue;
          if (this.factoryData.list.length == 0) {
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

    // 新增
    addFactory() {
      this.dialogFactory = true;
      this.$refs["addForm"].resetFields();
      this.editBtn = false;
      this.addData = {};
    },
    add() {
      this.$refs["addForm"].validate(valid => {
        if (valid) {
          save(this.addData).then(data => {
            if (data.successful) {
              if (this.editBtn) {
                this.$message({
                  message: "编辑成功",
                  type: "success"
                });
              } else {
                this.$message({
                  message: "新增成功",
                  type: "success"
                });
              }
              this.addData = {};
              this.getFactoryData();
              this.closeDialog();
            } else {
              this.$message.error(data.resultHint);
            }
          });
        }
      });
    },

    // 编辑
    edit(id) {
      this.dialogFactory = true;
      getFactory(id).then(data => {
        if (data.successful) {
          this.addData = data.resultValue;
          this.editBtn = true;
        } else {
          this.$message.error(data.resultHint);
        }
      });
    },

    // 删除
    del(id) {
      this.$confirm("确认删除吗", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      })
        .then(() => {
          delFactory(id).then(data => {
            if (data.successful) {
              this.$message({
                type: "success",
                message: "删除成功!"
              });
              this.getFactoryData();
            } else {
              this.$message.error(data.resultHint);
            }
          });
        })
        .catch(() => {
          this.$message({
            type: "info",
            message: "已取消删除"
          });
        });
    }
  }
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

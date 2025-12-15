<template>
  <div>
    <el-form ref="form" :inline="true" :model="form">
      <el-form-item label="用户名：">
        <el-input v-model="form.name" maxlength="20"></el-input>
      </el-form-item>
      <el-form-item label="用户编号：">
        <el-input v-model="form.no" maxlength="20"></el-input>
      </el-form-item>
      <el-form-item class="fl_r">
        <el-button type="primary" @click="getUserData(0)" icon="el-icon-search">
          查询
        </el-button>
        <el-button
          type="primary"
          @click="addUser()"
          icon="el-icon-plus"
          
        >
          新增用户
        </el-button>
      </el-form-item>
    </el-form>
    <el-table
      v-loading="loading"
      :data="userData.list"
      @selection-change="handleSelectionChange"
      border
      stripe
    >
      <el-table-column type="index" label="#"> </el-table-column>
      <el-table-column prop="name" label="用户名"> </el-table-column>
      <el-table-column prop="no" label="用户编号"> </el-table-column>
      <el-table-column prop="trueName" label="姓名"> </el-table-column>
      <el-table-column prop="phone" label="手机号"></el-table-column>
      <el-table-column prop="email" label="邮箱"></el-table-column>
      <el-table-column fixed="right" label="操作" width="150">
        <template slot-scope="scope">
          <el-button type="text" size="small" @click="detail(scope.row.id)"
            >详情</el-button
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
                  @click="edit(scope.row.id)"
                  
                  >编辑</el-button
                >
              </el-dropdown-item>
              <el-dropdown-item>
                <el-button
                  type="text"
                  size="small"
                  @click="del(scope.row.id)"
                  
                  >删除</el-button
                >
              </el-dropdown-item>
              <el-dropdown-item>
                <el-button
                  type="text"
                  size="small"
                  @click="role(scope.row.id)"
                  
                  >角色</el-button
                >
              </el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
        </template>
      </el-table-column>
    </el-table>

    <!-- 页尾 -->
    <pager
      :pageIndex.sync="form.page"
      :pageSize.sync="form.limit"
      :totalItemCount="form.total"
      @change="getUserData"
    ></pager>

    <!-- 新增、修改用户-->
    <el-dialog
      :title="editBtn ? '编辑用户' : '新增用户'"
      :append-to-body="true"
      :visible.sync="dialogUser"
      :width="dialogWidth"
      center
      :show-close="false"
      :close-on-click-modal="false"
      :close-on-press-escape="false"
    >
      <el-form
        class="add_form"
        label-width="30%"
        ref="addData"
        :rules="rules"
        :model="addData"
      >
        <el-form-item label="用户名：" prop="name">
          <el-input
            v-model="addData.name"
            maxlength="20"
            :disabled="editBtn"
          ></el-input>
        </el-form-item>
        <el-form-item label="用户编号：" prop="no">
          <el-input
            v-model="addData.no"
            maxlength="20"
          ></el-input>
        </el-form-item>
        <el-form-item v-if="!editBtn" label="用户密码：" prop="password">
          <el-input
            v-model="addData.password"
            type="password"
            maxlength="16"
            show-password
          ></el-input>
        </el-form-item>
        <el-form-item label="真实姓名：" prop="trueName">
          <el-input v-model="addData.trueName" maxlength="20"></el-input>
        </el-form-item>
        <el-form-item label="手机号：" prop="phone">
          <el-input
            v-model="addData.phone"
            maxlength="11"
            type="number"
          ></el-input>
        </el-form-item>
        <el-form-item label="邮箱：" prop="email">
          <el-input v-model="addData.email" ></el-input>
        </el-form-item>
        <el-form-item label="用户类型：" prop="type">
          <el-select
            v-model="addData.type"
            @change="changeType"
          >
            <el-option label="请选择" value=""></el-option>
            <el-option label="普通用户" value="0"></el-option>
            <el-option label="管理员" value="1"></el-option>
         
          </el-select>
        </el-form-item>
        <el-form-item label="备注：" prop="memo">
          <el-input type="textarea" v-model="addData.memo" ></el-input>
        </el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="closeDialog">取 消</el-button>
        <el-button type="primary" @click="add">确 定</el-button>
      </span>
    </el-dialog>

    <!-- 角色分配 -->
    <el-dialog
      :append-to-body="true"
      title="分配角色"
      :visible.sync="dialogVisible"
      :show-close="false"
      :close-on-click-modal="false"
      :width="dialogWidth"
      center
    >
      <el-row>
        <el-col :span="6" v-for="(item, index) in roleData" :key="index">
          <el-checkbox v-model="item.isChoice"
            >{{ item.name }}
          </el-checkbox>
        </el-col>
      </el-row>
      <div slot="footer" class="dialog-footer">
        <el-button @click="cancelRole">取 消</el-button>
        <el-button type="primary" @click="confirmRole">确 定</el-button>
      </div>
    </el-dialog>

    <el-dialog
      title="用户详情"
      :append-to-body="true"
      :visible.sync="dialogDetail"
      :width="dialogWidth"
      center
    >
      <el-form label-position="left" size="small">
        <el-row>
          <el-col :span="12">
            <el-form-item label="用户名：">
              <span>{{ detailData.name }}</span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="用户编号：">
              <span>{{ detailData.no }}</span>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="手机号：">
              <span>{{ detailData.phone }}</span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="用户类型：">
              <span>{{detailData.type=='0'?'普通用户':'管理员'	}}</span>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="真实姓名：">
              <span>{{ detailData.trueName }}</span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="邮箱：">
              <span>{{ detailData.email }}</span>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item label="备注：">
              <span>{{ detailData.meme }}</span>
            </el-form-item>
          </el-col>
          
        </el-row>
      </el-form>
    </el-dialog>
  </div>
</template>
<style>
.el-dropdown-link {
  cursor: pointer;
  color: #409eff;
  font-size: 12px;
}
</style>
<script>
import Pager from "@/components/Pager";
import {pageByParam,save,delUser,getUser, assignRole} from "@/api/User/User";
import { getRoleByUserId } from "@/api/Role/Role";

export default {
  components: {
    Pager,
  },
  data() {
    return {
      form: {
        name: "",
        no:"",
        page: 1,
        limit: 10,
        total: 0,
        type: "",
      },
      typeOption: [
        {
          value: "0",
          label: "普通员工",
        },
        {
          value: "1",
          label: "管理员",
        },
        
      ],
      userData: {},
      addData: {},
      dialogUser: false,
      editBtn: false,
      dialogVisible: false,
      userId: "",
      roleData: [],
      dialogDetail: false,
      detailData: [],
      showBatch: false,
      showEnable: 0,
      selectedArr: [],
      rules: {
        name: [
          { required: true, message: "请输入用户名", trigger: "blur" },
        ],
        password: [
          { required: true, message: "请输入密码", trigger: "blur" },
        ],
        trueName: [{ required: true, message: "请输入真实姓名", trigger: "blur" }],
        
      },
      loading: true,
      dialogWidth: "40%",
    };
  },
  mounted() {
    this.getUserData();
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
    //关闭弹框，取消表单验证
    closeDialog() {
      this.dialogUser = false;
      this.$refs.addData.resetFields();
    },
    changeType() {
      delete this.addData.userTypeId;
      if (this.$refs.userTypeId) {
        this.$refs.userTypeId.clearValidate();
      }
    },
    // 加载列表数据
    getUserData(searchType) {
      if (searchType == 0) {
        this.form.page = 1;
      }
      pageByParam(this.form).then((data) => {
        if (data.successful) {
          this.userData = data.resultValue;
          if (this.userData.list.length == 0) {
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
    addUser() {
      this.dialogUser = true;
      
      this.editBtn = false;
      this.addData = {};
      this.$nextTick(() => {
        this.$refs.addData.clearValidate()
      })
      
    },
    add() {
      this.$refs["addData"].validate((valid) => {
        if (valid) {
          save(this.addData).then((data) => {
            if (data.successful) {
              if (this.editBtn) {
                this.$message({
                  message: "编辑成功",
                  type: "success",
                });
              } else {
                this.$message({
                  message: "新增成功",
                  type: "success",
                });
              }
              this.addData = {};
              this.getUserData();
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
      this.dialogUser = true;
      getUser(id).then((data) => {
        if (data.successful) {
          this.addData = data.resultValue;
          this.addData.type = this.addData.type + "";
          this.editBtn = true;
        } else {
          this.$message.error(data.resultHint);
        }
      });
    },
    // 详情
    detail(id) {
      this.dialogDetail = true;
      getUser(id).then((data) => {
        if (data.successful) {
          this.detailData = data.resultValue;
        }
      });
    },
    
    
    // 删除
    del(id) {
      this.$confirm("确认删除吗", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      })
        .then(() => {
          delUser(id).then((data) => {
            if (data.successful) {
              this.$message({
                type: "success",
                message: "删除成功!",
              });
              this.getUserData();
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
    // 多选
    handleSelectionChange(val) {
      if (val.length > 1) {
        this.selectedArr = val;
        this.showBatch = true;
        val.every((x) => x.isEnable == "0")
          ? (this.showEnable = 2)
          : val.every((x) => x.isEnable == "1")
          ? (this.showEnable = 1)
          : (this.showEnable = 0);
      } else {
        this.showBatch = false;
        this.showEnable = 0;
      }
    },
    // 分配角色
    role(id) {
      this.userId = id;
      // 获取已有角色和所有角色列表
      getRoleByUserId(id).then((data) => {
        if(data.successful){
          
          this.dialogVisible = true;
          let oldRole = data.resultValue.userRole
          this.roleData = data.resultValue.allRole
          this.roleData.forEach((x) => {
            oldRole.forEach((y) => {
              if (y.id == x.id) {
                this.$set(x, "isChoice", true);
                //x.isChoice = true;
              }
            });
          });
        }
        
      });
    },
    // 取消分配角色
    cancelRole() {
      this.roleData = [];
      this.dialogVisible = false;
    },
    // 提交分配角色
    confirmRole() {
      var choiceArr = this.roleData.filter((x) => x.isChoice == true);
      var roleIds = [];
      choiceArr.forEach((x) => {
        roleIds.push(x.id);
      });
      let obj = {
        roleIds: roleIds,
        userId: this.userId,
      };
      assignRole(obj).then((data) => {
        if (data.successful) {
          this.$message({
            type: "success",
            message: "分配角色成功!",
          });
          this.dialogVisible = false;
        } else {
          this.$message.error(data.resultHint);
          this.dialogVisible = false;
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


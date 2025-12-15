<template>
  <div>
    <el-form ref="form" :inline="true" :model="form">
      <el-form-item label="标题：">
        <el-input v-model="form.title" maxlength="20"></el-input>
      </el-form-item>
  
      
      <el-form-item>
        <el-button type="primary" @click="getExperienceData(0)" icon="el-icon-search">查询</el-button>
        <el-button
          type="primary"
          @click="addExperience()"
          icon="el-icon-plus"
          
        >
          新增经验
        </el-button>
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" 
              :data="experienceData.list" border stripe>
      <el-table-column type="index" label="#">
      </el-table-column>
      <el-table-column prop="title" label="标题">
      </el-table-column>
      <el-table-column prop="content" label="内容">
      </el-table-column>
      <el-table-column prop="createTime" label="创建日期">
      </el-table-column>
      <el-table-column fixed="right" label="操作" width="150">
        <template slot-scope="scope">
          <el-button type="text" size="small" @click="toDetail(scope.row.id)"
          >详情
          </el-button>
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
             
            </el-dropdown-menu>
          </el-dropdown>
        </template>
      </el-table-column>
    </el-table>
    <!-- 页尾 -->
    <pager :pageIndex.sync="form.page" :pageSize.sync="form.limit"
           :totalItemCount="form.total" @change="getExperienceData"></pager>

    <el-dialog title="经验详情" :append-to-body="true"
               :visible.sync="dialogDetail" :width="dialogWidth" center
               :close-on-press-escape="false">

      <el-card class="box-card">
        <div slot="header" class="clearfix">
          <span>{{ detail.contractTitle }}</span>
        </div>
        <el-form size="small" label-width="130px">
          <el-col :span="12">
            <el-form-item label="标题：">
              <span>{{ detail.title }}</span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="创建日期：">
              <span>{{ detail.createTime }}</span>
            </el-form-item>
          </el-col>
         
          <el-col :span="24">
            <el-form-item label="经验内容：">
              <span>{{ detail.content }}</span>
            </el-form-item>
          </el-col>
          
         
          <el-col :span="24">
            <el-form-item label="附件：">
              <span><a v-if="detail.experienceFile" :href="'api/minio/download/'+detail.experienceFile">{{ detail.experienceFile }}</a></span>
            </el-form-item>
          </el-col>
        
        </el-form>
      </el-card>
    </el-dialog>

     <!-- 新增、修改经验-->
    <el-dialog
      :title="editBtn ? '编辑经验' : '新增经验'"
      :append-to-body="true"
      :visible.sync="dialogExperience"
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
        <el-form-item label="标题：" prop="title">
          <el-input
            v-model="addData.title"
            maxlength="20"
           
          ></el-input>
        </el-form-item>
        <el-form-item label="内容：" prop="content">
          <el-input type="textarea" v-model="addData.content" maxlength="200" ></el-input>
        </el-form-item>

        <el-form-item label="附件：">
          <el-upload
            accept=".pdf"
            :action="''"
            :file-list="modeList"
            :on-remove="handleRemove"
            :http-request="modeUpload"
            :limit="1">
            <el-button type="primary" size="small" slot="trigger">选择文件</el-button>
            <el-button style="margin-left: 10px;" size="small" type="success" @click="upload">上传到服务器</el-button>
            <div slot="tip" class="el-upload__tip">请上传PDF文件，且不超过5M</div>
          </el-upload>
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
import {
  pageByParam,
  save,
  getExperience,
  delExperience,
  upload
} from "@/api/Experience/Experience";

export default {
  components: {
    Pager
  },
  data() {
    return {
      form: {
        page: 1,
        limit: 10,
        total: 0
      },

      experienceData: {},
      addData: {},
      detail: {},
      loading: true,
      dialogDetail: false,
      detailData: [],
      dialogExperience: false,
      dialogWidth: "40%",
      editBtn: false,
      dialogVisible: false,
      experienceFile:"",
      modeList: [],
      mode: {},
      rules: {
        title: [
          { required: true, message: "请输入标题", trigger: "blur" }
        ]
      }
    };
  },
  mounted() {
    this.getExperienceData(0);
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
      this.dialogExperience = false;
      this.$refs.addForm.resetFields();
      this.modeList = [];
    },

     // 删除
    handleRemove(file, fileList) {
      this.mode = {};
    },
     modeUpload(item) {
      this.mode = item.file;
    },
    //文件上传
    upload() {
      if (!this.mode.uid) {
        this.$message.error("请先选择文件");
      } else {
        let size = this.mode.size;
        if (size / (1024 * 1024) > 5) {
          this.$message.error("文件大小不能超过5M");
          this.mode = "";
        } else {
          let fd = new FormData();
          fd.append("file", this.mode);
          upload(fd).then(data => {
            if (data.successful) {
              this.$message({
                type: "success",
                message: "上传成功!"
              });
              this.experienceFile = data.resultValue;
            } else {
              this.$message.error(data.resultHint);
            }
          });
        }
      }
    },

    // 获取经验列表
    getExperienceData(searchType) {
      if (searchType == 0) {
        this.form.page = 1;
      }
      pageByParam(this.form).then(data => {
        if (data.successful) {
          this.experienceData = data.resultValue;
          if (this.experienceData.list.length == 0) {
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
    addExperience() {
      this.dialogExperience = true;
      this.$refs["addForm"].resetFields();
      this.editBtn = false;
      this.addData = {};
    },
    add() {

      this.$refs["addForm"].validate(valid => {
        this.addData.experienceFile = this.experienceFile;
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
              this.experienceFile = "";
              this.mode = "";
              this.addData = {};
              this.getExperienceData();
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
      this.dialogExperience = true;
      getExperience(id).then(data => {
        if (data.successful) {
          this.addData = data.resultValue;
          this.editBtn = true;
        } else {
          this.$message.error(data.resultHint);
        }
      });
    },

    // 详情
    toDetail(id) {
      this.dialogDetail = true;
      getExperience(id).then(data => {
        if (data.successful) {
          this.detail = data.resultValue;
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
          delExperience(id).then(data => {
            if (data.successful) {
              this.$message({
                type: "success",
                message: "删除成功!"
              });
              this.getExperienceData();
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

<template>
  <el-dialog
    :visible="visible"
    :modal="true"
    :width="dialogWidth"
    :title="title"
    center
    :show-close="false"
    :close-on-click-modal="false"
    :close-on-press-escape="false"
  >
    <el-form
      ref="form"
      :model="form"
      label-width="150px"
      label-position="right"
    >
      <el-row>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="电站图片：">
              <el-upload
                action="#"
                list-type="picture-card"
                accept=".jpg, .jpeg, .png"
                :on-success="uploadSuccess"
                :on-error="uploadError"
                :on-remove="handleRemove"
                :http-request="(param) => uploadSectionFile(param)"
                :file-list="fileList"
                :limit="limit"
                :on-change="onChange"
                :class="{hide:hideUpload}"
                ref="upload"
              >
                <i slot="default" class="el-icon-plus"></i>
                <div slot="file" slot-scope="{ file }" style="height: 100%">
                  <img style="width: 100%;height: 100%;object-fit:cover;"
                    class="el-upload-list__item-thumbnail"
                    :src="file.url"
                    alt=""
                  />
                  <span class="el-upload-list__item-actions">
                    <span
                      class="el-upload-list__item-preview"
                      @click="handlePictureCardPreview(file)"
                    >
                      <i class="el-icon-zoom-in"></i>
                    </span>
                    <span
                      v-if="!disabled"
                      class="el-upload-list__item-delete"
                      @click="handleRemove(file)"
                    >
                      <i class="el-icon-delete"></i>
                    </span>
                  </span>
                </div>
                <div slot="tip" class="el-upload__tip" style="color: #f00">
                  只能上传jpg/png文件，且不超过5M
                </div>
              </el-upload>
              <el-dialog :visible.sync="dialogVisible">
                <img width="100%" :src="dialogImageUrl" alt="" />
              </el-dialog>
            </el-form-item>
          </el-col>
        </el-row>
      </el-row>
      
    </el-form>
    <span slot="footer" class="dialog-footer">
      <el-button type="primary" @click="onSubmit">提交</el-button>
      <el-button @click="closeDialog">取消</el-button>
    </span>
  </el-dialog>
</template>
<script>
import { savePhoto,upload,getStationDetail } from "@/api/Station/Station";

export default {
  data() {
    return {
      form: {},
      title: "",
      visible: false,
      id: "",
      dialogWidth: "40%",
      fileList: [],
      limit:1,
      dialogImageUrl: "",
      dialogVisible: false,
      disabled: false,
      hideUpload: false,
    };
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
        this.dialogWidth = "40%";
      } else {
        this.dialogWidth = "400px";
      }
    },
    //删除图片
    handleRemove(file) {
      let fileList = this.$refs.upload.uploadFiles;
      let index = fileList.findIndex(fileItem => {
        return fileItem.uid === file.uid;
      });
      fileList.splice(index, 1);
      this.fileList = fileList;
      this.hideUpload = this.fileList.length >= this.limit;
    },
    //自定义上传
    uploadSectionFile(param) {
      let fileObj = param.file;
      let form = new FormData();
      let size = param.file.size;

      let picName = param.file.name;
      let nameFormat = picName.split(".");

      //判断图片格式是否正确
      if (
        nameFormat[1] == "gif" ||
        nameFormat[1] == "png" ||
        nameFormat[1] == "jpg" ||
        nameFormat[1] == "jpeg" ||
        nameFormat[1] == "JPG" ||
        nameFormat[1] == "JPEG" ||
        nameFormat[1] == "PNG"
      ) {
        if (size / (1024 * 1024) > 5) {
          this.$message.error("文件大小不能超过5M");
          this.handleRemove(param);
          return;
        } else {
          // 文件对象
          form.append("file", fileObj);
          upload(form)
            .then(res => {
              param.onSuccess(res);
            })
            .catch(({ err }) => {
              param.onError(err);
            });
        }
      } else {
        this.$message.error("请选择正确的图片格式");
        this.handleRemove(param);
        return;
      }
    },
    //图片上传成功
    uploadSuccess(response, file) {
      this.fileList = [];
      this.fileList.push(file);
    },
    //图片上传失败
    uploadError(err) {
      console.log(err);
    },

    //放大查看照片
    handlePictureCardPreview(file) {
      this.dialogImageUrl = file.url;
      this.dialogVisible = true;
    },
    
    onChange(){
      this.hideUpload = this.fileList.length >= this.limit;//this.limit就是图片数量

      
    },

    

    //显示窗口
    showDialog(id, name) {
      this.title = name + "-" + "图片上传";
      this.id = id;
      this.form = {};
      this.visible = true;
      this.loadData();
    },
    loadData() {
      getStationDetail().then(data => {
        if (data.successful) {
          this.form = data.resultValue;
          if (this.form.photoPath) {
            let url =
              (process.env.NODE_ENV === "development" ? "/api" : process.env.VUE_APP_BASE_API) + "/minio/preViewPicture/" + this.form.photoPath;
            let file = { name: this.form.photoPath, url: url };
            this.fileList.push(file);
            this.hideUpload = this.fileList.length >= this.limit;
          }
          
         
        } 
      });
      
    },
    //取消方法
    closeDialog() {
      this.title = "";
      this.id = "";
      // 关闭弹窗，触发父组件修改visible值
      this.$emit("close");
      this.visible = false;
      this.$refs.form.resetFields();
      this.fileList = [];
      this.hideUpload = false
    },
    
    onSubmit(){
      if (this.fileList.length > 0) {
        this.form.photo = this.fileList[0].response.resultValue;
      }
      this.form.station= this.id;
      savePhoto(this.form).then(data => {
        if(data.successful){
          this.$message({
            type: "success",
            message: "图片上传成功!",
            
          });
        }else {
          this.$message.error("图片上传失败！" + data.resultHint);
        }
        this.closeDialog()
      });
    }
    
    
  }
};
</script>
<style>
.hide .el-upload--picture-card {
	display: none;
}
</style>


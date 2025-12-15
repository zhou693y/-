<template>
  <el-dialog :title="title" :append-to-body="true"
             :visible.sync="dialogAdd" :width="dialogWidth" center
             :show-close="false" :close-on-click-modal="false"
             :close-on-press-escape="false">
    <div class="mainInput">
      <el-form ref="addForm" :model="addForm" label-position="right" label-width="150px" :rules="rules">
        <el-form-item label="处理人：" prop="userName" >
          <el-input v-model="addForm.userName" :disabled="disabled" maxlength="20"></el-input>
        </el-form-item>
        <el-form-item label="处理方法：" prop="handleMethod" >
          <el-select v-model="addForm.handleMethod" >
            <el-option label="维护" :value="1"></el-option>
            <el-option label="更换设备" :value="2"></el-option>
            <el-option label="其他" :value="3"></el-option>
          </el-select>
         </el-form-item>  
        <el-form-item label="工单状态：" prop="orderStatus">
          <el-select v-model="addForm.orderStatus" >
            <el-option label="请选择" value=""></el-option>
            <el-option label="处理中" :value="2"></el-option>
            <el-option label="已解决" :value="3"></el-option>
            <el-option label="关闭" :value="4"></el-option>
          </el-select>
        </el-form-item>
       
        <el-form-item label="工单最新处理措施：" prop="handleDesc">
          <el-input type="textarea" v-model="addForm.handleDesc"></el-input>
        </el-form-item>
        
      </el-form>
    </div>
    <span slot="footer" class="dialog-footer">
      <el-button @click="closeDialog()">取 消</el-button>
      <el-button type="primary" @click="confirm()">确 定</el-button>
    </span>
  </el-dialog>
</template>

<script>
import { handle} from "@/api/Inspection/Inspection";
export default {
  name: "OrderHandle",
  data() {
    return {
      addForm: {},
      dialogAdd: false,
      dialogWidth: "50%",
      disabled: true,
      id:"",
      title:"",
      rules: {
        handleDesc: [{ required: true, message: "请输入工单最新处理措施", trigger: "blur" },],
        handleMethod: [{ required: true, message: "请选择处理方法", trigger: "blur" },],
        orderStatus: [{ required: true, message: "请选择工单状态", trigger: "blur" },],
        userName: [{ required: true, message: "请填写工单处理人", trigger: "blur" },],
       
        
        
      },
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
        this.dialogWidth = "50%";
      } else {
        this.dialogWidth = "500px";
      }
    },

    

    //显示处理工单窗口
    showDialog(id,title) {
      if (id) {
        this.title = title + "-" + "故障工单处理";
        this.id = id;
      } 
      this.dialogAdd = true;
      this.addForm={};
      this.addForm.userName= localStorage.getItem('userName');
    },

    

    //关闭新增-修改窗口
    closeDialog() {
      this.$refs.addForm.resetFields();
      this.dialogAdd = false;
      this.addForm ={};
      this.$emit("close");
      
    },

    //确认提交窗口
    confirm() {
      this.$refs.addForm.validate((valid) => {
        if (valid) {
          this.addForm.workOrder= this.id
          this.addForm.user=localStorage.getItem('userId')
          handle(this.addForm).then((data) => {
            if (data.successful) {
              if (this.edit) {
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
              this.addForm = {};
              this.closeDialog();
            } else {
              this.$message.error(data.resultHint);
            }
          });
        }
      });
    },
    
    
  }
}
</script>

<style scoped>
.mainInput .el-input {
  width: 70%;
}
</style>

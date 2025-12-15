<template>
  <el-dialog :title="edit?'编辑故障工单':'新增故障工单'" :append-to-body="true"
             :visible.sync="dialogAdd" :width="dialogWidth" center
             :show-close="false" :close-on-click-modal="false"
             :close-on-press-escape="false">
    <div class="mainInput">
      <el-form ref="addForm" :model="addForm" label-position="right" label-width="150px" :rules="rules">
        <el-col :span="12">
          <el-form-item label="工单标题：" prop="title">
            <el-input v-model="addForm.title"></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="工单处理人：" prop="operateUsers">
            <el-select v-model="addForm.operateUsers" multiple placeholder="请选择" >
              <el-option
                v-for="item in userArr"
                :key="item.id"
                :label="item.name"
                :value="item.id">
              </el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="设备类型：" prop="deviceType">
             <el-select v-model="addForm.deviceType" @change="typeChange">
               <el-option label="请选择" value=""></el-option>
               <el-option label="集中式逆变器" :value="0"></el-option>
               <el-option label="直流汇流箱" :value="1"></el-option>
               <el-option label="直流汇流柜" :value="2"></el-option>
               <el-option label="气象站" :value="3"></el-option>
			   <el-option label="电表" :value="4"></el-option>
             </el-select>
           </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="故障设备：" prop="devices">
            <el-select v-model="addForm.devices" multiple placeholder="请选择" >
              <el-option
                v-for="item in deviceArr"
                :key="item.id"
                :label="item.name"
                :value="item.id">
              </el-option>
            </el-select>
          </el-form-item> 
        </el-col>
        <el-col :span="12">
          <el-form-item label="故障开始时间：" prop="exceptionTime">
            <el-date-picker v-model="addForm.exceptionTime" type="datetime"  value-format="yyyy-MM-dd HH:mm" placeholder="故障开始时间"></el-date-picker>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="预计恢复时间：" prop="forecastTime">
            <el-date-picker v-model="addForm.forecastTime" type="datetime"  value-format="yyyy-MM-dd HH:mm" placeholder="预计恢复时间"></el-date-picker>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="工单来源：" prop="type" >
            <el-select v-model="addForm.type" >
              <el-option label="手动生成" :value="1"></el-option>
              <el-option label="自动生成" :value="0"></el-option>
              
            </el-select>
           </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="提报人员：" prop="userName" >
            <el-input v-model="addForm.userName" :disabled="disabled"></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="工单状态：" prop="status">
            <el-select v-model="addForm.status" >
              <el-option label="请选择" value=""></el-option>
              <el-option label="新建" :value="1"></el-option>
              <el-option label="处理中" :value="2"></el-option>
              <el-option label="已解决" :value="3"></el-option>
              <el-option label="关闭" :value="4"></el-option>
            </el-select>
          </el-form-item>
        </el-col>
       <el-col :span="12">
          <el-form-item label="故障现象：" prop="orderDesc">
            <el-input type="textarea" v-model="addForm.orderDesc"></el-input>
          </el-form-item>
        </el-col>
      </el-form>
    </div>
    <span slot="footer" class="dialog-footer">
      <el-button @click="closeDialog()">取 消</el-button>
      <el-button type="primary" @click="confirm()">确 定</el-button>
    </span>
  </el-dialog>
</template>

<script>
import { getDetail, save} from "@/api/Inspection/Inspection";
import { getUserList } from "@/api/User/User";
import { getDeviceListByType } from "@/api/Device/Device";
export default {
  name: "AddOrder",
  data() {
    return {
      edit: false,
      addForm: {},
      dialogAdd: false,
      dialogWidth: "50%",
      userArr: [],
      deviceArr:[],
      disabled: true,
      rules: {
        title: [{ required: true, message: "请输入工单标题", trigger: "blur" },],
        operateUsers: [{ required: true, message: "请选择工单处理人", trigger: "blur" },],
        deviceType: [{ required: true, message: "请选择设备类型", trigger: "blur" },],
        devices: [{ required: true, message: "请选择故障设备", trigger: "blur" },],
        orderDesc: [{ required: true, message: "请填写故障现象", trigger: "blur" },],
        exceptionTime: [{ required: true, message: "请选择故障开始时间", trigger: "blur" },],
        forecastTime: [{ required: true, message: "请选择预计恢复时间", trigger: "blur" },],
        type: [{ required: true, message: "请选择工单来源", trigger: "blur" },],
        userName: [{ required: true, message: "请输入提报人员姓名", trigger: "blur" },],
        status: [{ required: true, message: "请选择工单状态", trigger: "blur" },],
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

    //显示工单新增-修改窗口
    showDialog(id) {

      //加载基础数据
      this.dialogAdd = true;
      this.addForm={};
      this.addForm.userName= localStorage.getItem('userName');
      this.addForm.user= localStorage.getItem('userId');
      
      //修改的场合
      if (id) {
        this.edit = true;
        getDetail(id).then(data => {
          if (data.successful) {
            this.addForm = data.resultValue;
            this.typeChange(this.addForm.deviceType,true);
          } else {
            this.$message.error(data.resultHint);
          }
        });
      }
     
      this.getUserList();
      
    },

    

    //关闭新增-修改窗口
    closeDialog() {
      this.$refs.addForm.resetFields();
      this.dialogAdd = false;
      this.edit = false;
      this.addForm ={};
      this.userArr =[];
      this.deviceArr=[];
      this.$emit("close");
      
    },

    //确认提交窗口
    confirm() {
      this.$refs.addForm.validate((valid) => {
        if (valid) {
          save(this.addForm).then((data) => {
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
              this.closeDialog();
            } else {
              this.$message.error(data.resultHint);
            }
          });
        }
      });
    },
    
    //获取用户列表
    getUserList(){
      getUserList().then(data => {
        if (data.successful) {
          this.userArr = data.resultValue;
          
        } else {
          this.$message.error("获取数据失败" + data.resultHint);
        }
      });
    },
    
    //设备类型改变，获取设备列表
    typeChange(value, flag){
      if (!flag) {
        delete this.addForm.devices;
      
      }
      getDeviceListByType(value).then(data =>{
        if (data.successful){
          this.deviceArr = data.resultValue;
        } else {
          this.$message.error(data.resultHint);
        }
      })
    }
  }
}
</script>

<style scoped>
.mainInput .el-input {
  width: 70%;
}

</style>

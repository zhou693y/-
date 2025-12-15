<template>
  <el-dialog :title="edit?'编辑巡检点':'新增巡检点'" :append-to-body="true"
             :visible.sync="dialogAdd" :width="dialogWidth" center
             :show-close="false" :close-on-click-modal="false"
             :close-on-press-escape="false">
    <div class="mainInput">
      <el-form ref="addForm" :model="addForm" label-position="right" label-width="160px" :rules="rules">
        
       <el-form-item label="巡检点名称：" prop="name">
       <el-input v-model="addForm.name"></el-input>
       </el-form-item>
       <el-form-item label="巡检点设备：" prop="deviceList">
       <el-select v-model="addForm.deviceList" multiple placeholder="请选择" >
         <el-option
             v-for="item in deviceArr"
             :key="item.id"
             :label="item.name"
             :value="item.id">
         </el-option>
       </el-select>
       </el-form-item>
       <el-form-item label="所属巡检项目：" prop="project" >
         <el-select v-model="addForm.project"  placeholder="请选择" @change="projectChange">
           <el-option
             v-for="item in projectArr"
             :key="item.id"
             :label="item.name"
             :value="item.id">
           </el-option>
         </el-select>
       </el-form-item>
       <el-form-item label="所属巡检内容及事项：" prop="itemList">
         <el-select v-model="addForm.itemList" multiple placeholder="请选择" >
           <el-option
               v-for="item in itemArr"
               :key="item.id"
               :label="item.memo"
               :value="item.id">
           </el-option>
         </el-select>
       </el-form-item>
	     <el-form-item label="备注：" prop="memo" >
        <el-input type="textarea" v-model="addForm.memo"></el-input>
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
import { getDetail, save,getItemListByProject,getProjectList} from "@/api/Inspection/InspectionPoint";
import { getDeviceList } from "@/api/Device/Device";
export default {
  name: "AddOrder",
  data() {
    return {
      edit: false,
      addForm: {},
      dialogAdd: false,
      dialogWidth: "50%",
      deviceArr:[],
      itemArr:[],
      projectArr:[],
      disabled: true,
      rules: {
        name: [{ required: true, message: "请输入巡检点名称", trigger: "blur" },],
        project: [{ required: true, message: "请选择所属巡检项目", trigger: "blur" },],
        deviceList: [{ required: true, message: "请选择巡检设备", trigger: "blur" },],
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
      
      //修改的场合
      if (id) {
        this.edit = true;
        getDetail(id).then(data => {
          if (data.successful) {
            this.addForm = data.resultValue;
            if(this.addForm.project){
              this.projectChange(this.addForm.project,true);
            }
          } else {
            this.$message.error(data.resultHint);
          }
        });
      }
      this.getDeviceList()
      this.getProjectList()
    },

    //获取所有设备列表
    getDeviceList(){
      getDeviceList().then(data => {
        if (data.successful) {
          this.deviceArr = data.resultValue;
        } else {
          this.$message.error("获取数据失败" + data.resultHint);
        }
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

    //关闭新增-修改窗口
    closeDialog() {
      this.$refs.addForm.resetFields();
      this.dialogAdd = false;
      this.edit = false;
      this.addForm ={};
      this.deviceArr=[];
      this.itemArr=[];
      this.projectArr=[];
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
    
    
    //巡检项目改变，获取巡检内容列表
    projectChange(value, flag){
      if (!flag) {
        delete this.addForm.itemList;
      }
      getItemListByProject(value).then(data =>{
        if (data.successful){
          this.itemArr = data.resultValue;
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

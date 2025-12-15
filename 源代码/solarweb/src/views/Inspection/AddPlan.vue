<template>
  <el-dialog :title="edit?'编辑巡检计划':'新增巡检计划'" :append-to-body="true"
             :visible.sync="dialogAdd" :width="dialogWidth" center
             :show-close="false" :close-on-click-modal="false"
             :close-on-press-escape="false">
    <div class="mainInput">
      <el-form ref="addForm" :model="addForm" label-position="right" label-width="150px" :rules="rules">
        
       <el-form-item label="巡检计划名称：" prop="name">
        <el-input v-model="addForm.name"></el-input>
       </el-form-item>
       <el-form-item label="巡检开始时间：" prop="beginDate">
         <el-date-picker v-model="addForm.beginDate" value-format="yyyy-MM-dd" placeholder="巡检开始时间"></el-date-picker>
       </el-form-item>
       <el-form-item label="巡检结束时间：" prop="endDate">
         <el-date-picker v-model="addForm.endDate"  value-format="yyyy-MM-dd" placeholder="巡检结束时间"></el-date-picker>
       </el-form-item>
       <el-form-item label="巡检间隔：" prop="intervals" >
        <el-input v-model="addForm.intervals" type="number"><template slot="append">天</template></el-input>
       </el-form-item>
       <el-form-item label="巡检时长：" prop="duration" >
        <el-input v-model="addForm.duration" type="number"><template slot="append">天</template></el-input>
       </el-form-item>
       
       <el-form-item label="巡检点：" prop="pointList" >
         <el-select v-model="addForm.pointList" multiple placeholder="请选择" >
           <el-option
               v-for="item in pointArr"
               :key="item.id"
               :label="item.name"
               :value="item.id">
           </el-option>
         </el-select>
       </el-form-item>
       <el-form-item label="巡检人员：" prop="userList">
         <el-select v-model="addForm.userList" multiple placeholder="请选择" >
           <el-option
               v-for="item in userArr"
               :key="item.id"
               :label="item.name"
               :value="item.id">
           </el-option>
         </el-select>
       </el-form-item>
       <el-form-item label="备注：" prop="memo" >
        <el-input v-model="addForm.memo" type="textarea"></el-input>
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
import { getPointList} from "@/api/Inspection/InspectionPoint";
import { getDetail, save } from "@/api/Inspection/InspectionPlan";
import { getUserList } from "@/api/User/User";
export default {
  name: "AddOrder",
  data() {
    return {
      edit: false,
      addForm: {},
      dialogAdd: false,
      dialogWidth: "50%",
      pointArr:[],
      userArr:[],
      disabled: true,
      rules: {
        name: [{ required: true, message: "请输入巡检计划名称", trigger: "blur" },],
        beginDate: [{ required: true, message: "请选择巡检开始时间", trigger: "blur" },],
        endDate: [{ required: true, message: "请选择巡检结束时间", trigger: "blur" },],
        intervals: [{ required: true, message: "请输入巡检间隔", trigger: "blur" }],
        duration: [{ required: true, message: "请输入巡检时长", trigger: "blur" }],
        pointList: [{ required: true, message: "请选择巡检点", trigger: "blur" },],
        userList: [{ required: true, message: "请选择巡检人员", trigger: "blur" },],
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
          } else {
            this.$message.error(data.resultHint);
          }
        });
      }
      this.getPointList()
      this.getUserList()
    },

    //获取所有巡检点列表
    getPointList(){
      getPointList().then(data => {
        if (data.successful) {
          this.pointArr = data.resultValue;
        } else {
          this.$message.error("获取数据失败" + data.resultHint);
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
    
    

    //关闭新增-修改窗口
    closeDialog() {
      this.$refs.addForm.resetFields();
      this.dialogAdd = false;
      this.edit = false;
      this.addForm ={};
      this.pointArr=[];
      this.userArr=[];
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
    
    
    
    
    
    
  }
}
</script>

<style scoped>
.mainInput .el-input {
  width: 70%;
}
</style>

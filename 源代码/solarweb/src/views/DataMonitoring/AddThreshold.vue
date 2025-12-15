<template>
  <el-dialog :title="edit?'编辑阈值设置':'新增阈值设置'" :append-to-body="true"
             :visible.sync="dialogAdd" :width="dialogWidth" center
             :show-close="false" :close-on-click-modal="false"
             :close-on-press-escape="false">
    <div class="mainInput">
      <el-form ref="addForm" :model="addForm" label-position="right" label-width="160px" :rules="rules">
       <el-col :span="12">
         <el-form-item label="报警分类：" prop="classification">
          <el-select v-model="addForm.classification" placeholder="请选择" @change="changeType">
            <el-option label="电站" :value="0"></el-option>
            <el-option label="汇流箱" :value="1"></el-option>
            <el-option label="逆变器" :value="2"></el-option>
            <el-option label="直流柜" :value="3"></el-option>
          </el-select>
         </el-form-item>
       </el-col>
       <el-col :span="12">
         <el-form-item label="报警级别：" prop="level">
          <el-select v-model="addForm.level" placeholder="请选择" >
            <el-option label="低" :value="0"></el-option>
            <el-option label="中" :value="1"></el-option>
            <el-option label="高" :value="2"></el-option>
          </el-select>
         </el-form-item>
       </el-col>
       <el-col :span="12">
         <el-form-item label="报警类型：" prop="type">
          <el-select v-model="addForm.type" placeholder="请选择" >
            <el-option label="效能比" :value="0" v-show="addForm.classification==0"></el-option>
            <el-option label="发电量" :value="1" v-show="addForm.classification==0"></el-option>
            <el-option label="电流/功率" :value="2" v-show="addForm.classification==1"></el-option>
            <el-option label="效率" :value="3" v-show="addForm.classification==2"></el-option>
            <el-option label="电流/功率" :value="4" v-show="addForm.classification==3"></el-option>
          </el-select>
         </el-form-item>
       </el-col>
       <el-col :span="12">
         <el-form-item label="判断周期：" prop="cycle">
          <el-select v-model="addForm.cycle" placeholder="请选择" >
            <el-option label="10分钟" :value="0"></el-option>
            <el-option label="30分钟" :value="1"></el-option>
            <el-option label="45分钟" :value="2"></el-option>
            <el-option label="1小时" :value="3"></el-option>
          </el-select>
         </el-form-item>
       </el-col>
       <el-col :span="12">
         <el-form-item label="周期开始时间：" prop="startTime">
          <el-select v-model="addForm.startTime" placeholder="请选择" >
            <el-option label="0时" :value="0"></el-option>
            <el-option label="1时" :value="1"></el-option>
            <el-option label="2时" :value="2"></el-option>
            <el-option label="3时" :value="3"></el-option>
            <el-option label="4时" :value="4"></el-option>
            <el-option label="5时" :value="5"></el-option>
            <el-option label="6时" :value="6"></el-option>
            <el-option label="7时" :value="7"></el-option>
            <el-option label="8时" :value="8"></el-option>
            <el-option label="9时" :value="9"></el-option>
            <el-option label="10时" :value="10"></el-option>
            <el-option label="11时" :value="11"></el-option>
            <el-option label="12时" :value="12"></el-option>
            <el-option label="13时" :value="13"></el-option>
            <el-option label="14时" :value="14"></el-option>
            <el-option label="15时" :value="15"></el-option>
            <el-option label="16时" :value="16"></el-option>
            <el-option label="17时" :value="17"></el-option>
            <el-option label="18时" :value="18"></el-option>
            <el-option label="19时" :value="19"></el-option>
            <el-option label="20时" :value="20"></el-option>
            <el-option label="21时" :value="21"></el-option>
            <el-option label="22时" :value="22"></el-option>
            <el-option label="23时" :value="23"></el-option>
          </el-select>
         </el-form-item>
       </el-col>
       <el-col :span="12">
         <el-form-item label="周期结束时间：" prop="endTime">
          <el-select v-model="addForm.endTime" placeholder="请选择" >
            <el-option label="0时" :value="0"></el-option>
            <el-option label="1时" :value="1"></el-option>
            <el-option label="2时" :value="2"></el-option>
            <el-option label="3时" :value="3"></el-option>
            <el-option label="4时" :value="4"></el-option>
            <el-option label="5时" :value="5"></el-option>
            <el-option label="6时" :value="6"></el-option>
            <el-option label="7时" :value="7"></el-option>
            <el-option label="8时" :value="8"></el-option>
            <el-option label="9时" :value="9"></el-option>
            <el-option label="10时" :value="10"></el-option>
            <el-option label="11时" :value="11"></el-option>
            <el-option label="12时" :value="12"></el-option>
            <el-option label="13时" :value="13"></el-option>
            <el-option label="14时" :value="14"></el-option>
            <el-option label="15时" :value="15"></el-option>
            <el-option label="16时" :value="16"></el-option>
            <el-option label="17时" :value="17"></el-option>
            <el-option label="18时" :value="18"></el-option>
            <el-option label="19时" :value="19"></el-option>
            <el-option label="20时" :value="20"></el-option>
            <el-option label="21时" :value="21"></el-option>
            <el-option label="22时" :value="22"></el-option>
            <el-option label="23时" :value="23"></el-option>
          </el-select>
         </el-form-item>
       </el-col>
       <el-col :span="12">
         <el-form-item label="是否启用：" prop="isEnable">
          <el-select v-model="addForm.isEnable" placeholder="请选择" >
            <el-option label="启用" :value="0"></el-option>
            <el-option label="禁用" :value="1"></el-option>
          </el-select>
         </el-form-item>
       </el-col>
       <el-col :span="12">
         <el-form-item label="备注：" prop="memo" >
          <el-input type="textarea" v-model="addForm.memo"></el-input>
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
import { getDetail, save} from "@/api/DataMonitoring/Threshold";
export default {
  name: "AddThreshold",
  data() {
    return {
      edit: false,
      addForm: {},
      dialogAdd: false,
      dialogWidth: "50%",
      disabled: true,
      rules: {
        classification: [{ required: true, message: "请选择报警分类", trigger: "change" },],
        cycle: [{ required: true, message: "请选择判断周期", trigger: "change" },],
        level: [{ required: true, message: "请选择报警级别", trigger: "change" },],
        startTime: [{ required: true, message: "请选择周期开始时间", trigger: "change" },],
        endTime: [{ required: true, message: "请选择周期结束时间", trigger: "change" },],
        type: [{ required: true, message: "请选择报警类型", trigger: "change" },],
        isEnable: [{ required: true, message: "请选择是否启用", trigger: "change" },],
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
    changeType(){
      delete this.addForm.type;
    },
    setDialogWidth() {
      var val = document.body.clientWidth;
      const def = 1000; // 默认宽度
      if (val > def) {
        this.dialogWidth = "50%";
      } else {
        this.dialogWidth = "500px";
      }
    },

    //显示阈值设置新增-修改窗口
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

    },

    //关闭新增-修改窗口
    closeDialog() {
      this.$refs.addForm.resetFields();
      this.dialogAdd = false;
      this.edit = false;
      this.addForm ={};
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

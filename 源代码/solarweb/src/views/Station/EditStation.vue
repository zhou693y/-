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
    <el-form ref="form" :model="form" label-width="150px" label-position="right" :rules="rules">
      <el-row>
        <el-col :span="8">
          <el-form-item label="电站编号：" prop="no">
            <el-input v-model="form.no" maxlength="20"></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="电站名称：" prop="name">
            <el-input v-model="form.name" maxlength="20"></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="电站简称：" prop="shortName">
            <el-input v-model="form.shortName" maxlength="20"></el-input>
          </el-form-item>
        </el-col>
      </el-row>
      
      <el-row>
        <el-col :span="8">
          <el-form-item label="电站类型：" prop="type">
            <el-select v-model="form.type">
              <el-option label="分布式电站" :value="0"></el-option>
              <el-option label="地面式电站" :value="1"></el-option>
              <el-option label="大棚电站" :value="2"></el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="电站状态：" prop="status">
            <el-select v-model="form.status">
              <el-option label="运行中" :value="0"></el-option>
              <el-option label="建设中" :value="1"></el-option>
              <el-option label="未开工" :value="2"></el-option>
              <el-option label="维修中" :value="3"></el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="电站业主：" prop="own">
            <el-input v-model="form.own" maxlength="20"></el-input>
          </el-form-item>
        </el-col>
      </el-row>
      
      <el-row>
        <el-col :span="8">
          <el-form-item label="并网时间：" prop="netTime">
            <el-date-picker type="date" value-format="yyyy-MM-dd" v-model="form.netTime" style="width: 100%"></el-date-picker>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="并网接入等级：" prop="joinLevel">
            <el-select v-model="form.joinLevel">
              <el-option label="35kV" :value="0"></el-option>
              <el-option label="110kV" :value="1"></el-option>
              <el-option label="400kV" :value="2"></el-option>
              <el-option label="600kV" :value="3"></el-option>
              
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="电站经度：" prop="lon">
            <el-input type="number" v-model="form.lon" maxlength="20"></el-input>
          </el-form-item>
        </el-col>
      </el-row>
      
      <el-row>
        <el-col :span="8">
          <el-form-item label="电站纬度：" prop="lat">
            <el-input type="number" v-model="form.lat" maxlength="20"></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="运维负责人：" prop="maintainPerson">
            <el-select v-model="form.maintainPerson" placeholder="请选择">
              <el-option
                v-for="item in maintainPersonArr"
                :key="item.id"
                :label="item.name"
                :value="item.id"
              >
              </el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="电站负责人：" prop="stationPerson">
            <el-select v-model="form.stationPerson" placeholder="请选择">
              <el-option
                v-for="item in stationPersonArr"
                :key="item.id"
                :label="item.name"
                :value="item.id"
              >
              </el-option>
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>
      
      <el-row>
        <el-col :span="8">
          <el-form-item label="电站施工负责人：" prop="constructionPerson">
            <el-input v-model="form.constructionPerson" maxlength="20"></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="电站设计负责人：" prop="designPerson">
            <el-input v-model="form.designPerson" maxlength="20"></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="售电方式：" prop="saleType">
            <el-select v-model="form.saleType">
              <el-option label="全额上网" :value="0"></el-option>
              <el-option label="自发自用" :value="1"></el-option>
              <el-option label="余电上网" :value="2"></el-option>
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>
      
      <el-row>
        <el-col :span="8">
          <el-form-item label="所在省份：" prop="provinceId">
            <el-select v-model="form.provinceId" placeholder="请选择" @change="provinceChange">
              <el-option v-for="item in provinceArr" :key="item.id" :label="item.province" :value="item.id"></el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="所在城市：" prop="cityId">
            <el-select v-model="form.cityId" placeholder="请选择" @change="cityChange">
              <el-option v-for="item in cityArr" :key="item.id" :label="item.city" :value="item.id"></el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="所在县：" prop="areaId">
            <el-select v-model="form.areaId" placeholder="请选择">
              <el-option v-for="item in areaArr" :key="item.id" :label="item.area" :value="item.id">
              </el-option>
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>
      
      <el-row>
        <el-col :span="8">
          <el-form-item label="具体地址：" prop="address">
            <el-input v-model="form.address" maxlength="20"></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="建设周期：" prop="buildCycle">
            <el-select v-model="form.buildCycle">
              <el-option label="1个月" :value="1"></el-option>
              <el-option label="2个月" :value="2"></el-option>
              <el-option label="3个月" :value="3"></el-option>
              <el-option label="4个月" :value="4"></el-option>
              <el-option label="5个月" :value="5"></el-option>
              <el-option label="6个月" :value="6"></el-option>
              <el-option label="7个月" :value="7"></el-option>
              <el-option label="8个月" :value="8"></el-option>
              <el-option label="9个月" :value="9"></el-option>
              <el-option label="10个月" :value="10"></el-option>
              <el-option label="11个月" :value="11"></el-option>
              <el-option label="12个月" :value="12"></el-option>
            </el-select>
            <template slot="append">个月</template>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="装机容量：" prop="installCapacity">
            <el-input type="number" v-model="form.installCapacity" maxlength="20"><template slot="append">MWp</template></el-input>
          </el-form-item>
        </el-col>
      </el-row>
      
      <el-row>
        <el-col :span="24">
          <el-form-item label="电站概况：" prop="stationDesc">
            <el-input type="textarea" v-model="form.stationDesc"></el-input>
          </el-form-item>
        </el-col>
      </el-row>
      
      <el-row>
        <el-col :span="24">
          <el-form-item label="组件信息：" prop="componentInfo">
            <el-input type="textarea" v-model="form.componentInfo" ></el-input>
          </el-form-item>
        </el-col>
      </el-row>
      
        
    </el-form>
    <span slot="footer" class="dialog-footer">
      <el-button type="primary" @click="onSubmit">提交</el-button>
      <el-button @click="closeDialog">取消</el-button>
    </span>
  </el-dialog>
</template>
<script>
import { save, getStationDetail } from "@/api/Station/Station";
import { getUserList} from "@/api/User/User";
import { provinces, city, area } from "@/api/Dictionary/Position";


export default {
  data() {
    return {
      rules: {
        no: {required: true, message: '请输入电站编号', trigger: 'change'},
        name: {required: true, message: '请输入电站名称', trigger: 'change'},
        installCapacity: {required: true, message: '请输入装机容量', trigger: 'change'},
        netTime: {required: true, message: '请选择并网时间', trigger: 'change'},
        status: {required: true, message: '请选择电站状态', trigger: 'change'},
        provinceId: {required: true, message: '请选择省份', trigger: 'change'},
        cityId: {required: true, message: '请选择城市', trigger: 'change'},
        areaId: {required: true, message: '请选择区县', trigger: 'change'},
      
      },
      form: {},
      title: "",
      visible: false,
      id: "",
      dialogWidth: "70%",
      disabled: false,
      maintainPersonArr:[],
      stationPersonArr:[],
      provinceArr: [],
      cityArr: [],
      areaArr: [],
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
        this.dialogWidth = "70%";
      } else {
        this.dialogWidth = "700px";
      }
    },
    
    //显示窗口
    showDialog(id, name) {
      if (id) {
        this.title = name + "-" + "信息修改";
        this.id = id;
      } 
      this.form = {};
      this.visible = true;
      this.loadData(id);
    },
    loadData(id) {
      if (id) {
        getStationDetail().then(data => {
          if (data.successful) {
            this.form = data.resultValue;
            if (this.form.provinceId) {
              this.provinceChange(this.form.provinceId, true);
              if (this.form.cityId) {
                this.cityChange(this.form.cityId, true);
              }
            }
           
          } else {
            this.$message.error(data.resultHint);
          }
        });
      } else {
        this.edit = false;
      }
      
      this.getUserList();
      this.getProvionce();
      
    },
    //取消方法
    closeDialog() {
      this.title = "";
      this.id = "";
      this.provinceArr = [];
      this.cityArr = [];
      this.areaArr = [];
      this.maintainPersonArr=[];
      this.stationPersonArr=[];
      // 关闭弹窗，触发父组件修改visible值
      this.$emit("close");
      this.visible = false;
      this.$refs.form.resetFields();
  
    },
    
    //获取运维负责人、电站负责人
    getUserList(){
      getUserList().then(data => {
        if (data.successful) {
          this.maintainPersonArr = data.resultValue;
          this.stationPersonArr = data.resultValue
        } else {
          this.$message.error("获取数据失败" + data.resultHint);
        }
      });
    },
    
    
    
    // 获取省份
    getProvionce() {
      provinces().then(data => {
        if (data.successful) {
          this.provinceArr = data.resultValue;
        } else {
          this.$message.error(data.resultHint);
        }
      });
    },
    // 选择省下拉框
    provinceChange(value, flag) {
      if (!flag) {
        delete this.form.cityId;
        delete this.form.areaId;
      }
      this.areaArr = [];
      city(value).then(data => {
        if (data.successful) {
          this.cityArr = data.resultValue;
        } else {
          this.$message.error(data.resultHint);
        }
      });
    },
    // 选择市下拉框
    cityChange(value, flag) {
      if (!flag) {
        delete this.form.areaId;
      }
      area(value).then(data => {
        if (data.successful) {
          this.areaArr = data.resultValue;
        } else {
          this.$message.error(data.resultHint);
        }
      });
    },

    // 保存
    onSubmit() {
      this.$refs.form.validate(valid => {
        if (valid) {
          if(!this.form.cityId){
            this.$message.error("请选择城市！");
            return ;
          }
          if(!this.form.areaId){
            this.$message.error("请选择区县！");
            return ;
          }
          save(this.form).then(data => {
            if (data.successful) {
              this.$message({
                type: "success",
                message: "编辑成功!"
              });
            this.closeDialog()
            } else {
              this.$message.error("编辑失败！" + data.resultHint);
            }
          });
        } else {
          return false;
        }
      });
    }
  }
};
</script>


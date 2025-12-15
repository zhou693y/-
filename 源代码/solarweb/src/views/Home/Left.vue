<template>
  <div>
    <div class="grid-ul grid-content">
      <div class="title">发电量</div>
      <el-row :gutter="20">
        <el-col :span="12">
          <div class="value">{{leftArray.dayKWh}}</div>
          <div class="label">今日发电量(kW·h)</div>
        </el-col>
        <el-col :span="12">
          <div class="value">{{leftArray.yearKWh}}</div>
          <div class="label">今年发电量(kW·h)</div>
        </el-col>
      </el-row>
    </div>
    <div class="grid-ul grid-content mt20">
      <div class="title">节煤量</div>
      <el-row :gutter="20">
        <el-col :span="12">
          <div class="value">{{leftArray.dayReduceCoal}}</div>
          <div class="label">今日节煤量(kg)</div>
        </el-col>
        <el-col :span="12">
          <div class="value">{{leftArray.yearReduceCoal}}</div>
          <div class="label">今年节煤量(kg)</div>
        </el-col>
      </el-row>
    </div>
    <div class="grid-ul grid-content mt20">
      <div class="title">C02减排量</div>
      <el-row :gutter="20">
        <el-col :span="12">
          <div class="value">{{leftArray.dayReduceCO2}}</div>
          <div class="label">今日减排量(kg)</div>
        </el-col>
        <el-col :span="12">
          <div class="value">{{leftArray.yearReduceCO2}}</div>
          <div class="label">今年减排量(kg)</div>
        </el-col>
      </el-row>
    </div>
    <div class="grid-ul grid-content mt20 h400">
      <div class="title">电站基本信息</div>
      <div class="info-row">
        <dl>
          <dt v-if="detailArray.name">电站名称：{{detailArray.name}}</dt>
        </dl>
        <dl>
          <dt v-if="detailArray.installCapacity">装机容量：{{detailArray.installCapacity}} MWp</dt>
        </dl>
        <dl>
          <dt v-if="detailArray.province || detailArray.city">所在城市：{{detailArray.province.province+detailArray.city.city}}</dt>
        </dl>
        <dl>
          <dt v-if="detailArray.saleType">售电方式：{{detailArray.saleType}}</dt>
        </dl>
        <dl>
          <dt v-if="detailArray.maintainPersonObj">运维负责人：{{detailArray.maintainPersonObj.name}}</dt>
        </dl>
        <dl>
          <dt v-if="detailArray.contractPower">年度合同发电量：{{detailArray.contractPower}} kW·h</dt>
        </dl>
        <dl>
          <dt v-if="detailArray.own">电站业主：{{detailArray.own}}</dt>
        </dl>
        <dl>
          <dt v-if="detailArray.status">电站状态：{{detailArray.status}}</dt>
        </dl>
      </div>
    </div>
  </div>
</template>

<script>
import { getStationDayAndYearPower } from "@/api/Home/Home";
import { getStationDetail } from "@/api/Station/Station";
export default {
  name: "Left",
  data: function() {
    return {
      leftArray: [],
      detailArray: []
    };
  },
  mounted() {
    this.leftInfo();
    this.information();
  },
  methods: {
    
    leftInfo() {
      getStationDayAndYearPower().then(data => {
        if (data.successful) {
          this.leftArray = data.resultValue;
        } else {
          this.$message.error(data.resultHint);
        }
      });
    },
    
    
    information() {
      getStationDetail().then(data => {
        if (data.successful) {
           this.detailArray = data.resultValue;
           if(this.detailArray.status == 0){
             this.detailArray.status ="运行中"
           }else if(this.detailArray.status == 1){
             this.detailArray.status ="建设中"
           }else if(this.detailArray.status == 2){
             this.detailArray.status ="未开工"
           }else{
             this.detailArray.status ="维修中"
           }
           
           if(this.detailArray.saleType == 1){
             this.detailArray.saleType ='全额上网 '
           }else if(this.detailArray.saleType == 2){
             this.detailArray.saleType ='自发自用'
           }else{
             this.detailArray.saleType ='余电上网'
           }
           
        } else {
          this.$message.error(data.resultHint);
        }
      });
    }, 
   
  }
};
</script>

<style scoped>
.info-row {
  line-height: 40px;
}
.info-row dl {
  padding: 0 15px;
  font-size: 14px;
  color: #fff;
  display: flex;
}
.info-row dl dt {
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}
.mt20 {
  margin-top: 20px;
}
.title {
  font-size: 18px;
  color: #fff;
  /* font-weight: bold; */
}
.value {
  font-size: 36px;
  font-weight: bold;
  font-family: Arial, Helvetica, sans-serif;
}
.label {
  font-size: 14px;
  color: #fff;
}
.grid-content {
  overflow: hidden;
  position: relative;
  background: #082540;
  height: 160px;
  padding: 0 15px;
  line-height: 52px;
  border-radius: 10px;
  -moz-box-shadow: 0px 0px 10px rgba(19, 47, 154, 0.19);
  -webkit-box-shadow: 0px 0px 10px rgba(19, 47, 154, 0.19);
  box-shadow: 0px 0px 10px rgba(19, 47, 154, 0.19);
}
.grid-content:before {
  content: "";
  height: 5px;
  width: 100%;
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
}
.grid-ul:nth-child(1) .value {
  color: #51b8f9;
}
.grid-ul:nth-child(2) .value {
  color: #ff6a6c;
}
.grid-ul:nth-child(3) .value {
  color: #58dbb4;
}
.grid-content:nth-child(1):before {
  background: #51b8f9;
}
.grid-content:nth-child(2):before {
  background: #ff6a6c;
}
.grid-content:nth-child(3):before {
  background: #58dbb4;
}
.h400 {
  height: 400px;
}
@media (max-width: 1440px) {
  .title {
    font-size: 16px;
  }
  .value {
    font-size: 22px;
  }
  .label {
    font-size: 12px;
  }
  .grid-content {
    height: 120px;
    padding: 0 10px;
    line-height: 40px;
  }
  .info-row {
    line-height: 30px;
  }
  .info-row dl {
    padding: 0 5px;
    font-size: 12px;
  }
  .h400 {
    height: 300px;
  }
}
</style>

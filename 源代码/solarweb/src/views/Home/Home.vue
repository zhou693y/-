<template>
  <div>
    <div class="ju-row">
      <div class="ju-col-2-6">
        <div class="grid-content vh">
          <div class="title">累计发电量</div>
          <div class="content1">
            {{indexTopArray.allKWh}}
            <span>kW·h</span>
          </div>
        </div>
      </div>
      <div class="ju-col-2-6">
        <div class="grid-content vh">
          <div class="title">日均发电量</div>
          <div class="content1">
            {{indexTopArray.averageKWh}}
            <span>kW·h</span>
          </div>
        </div>
      </div>
      <div class="ju-col-2-6">
        <div class="grid-content vh">
          <div class="title">累计收入</div>
          <div class="content1">
            {{indexTopArray.allInCome}}
            <span>万元</span>
          </div>
        </div>
      </div>
      <div class="ju-col-2-6">
        <div class="grid-content vh">
          <div class="title">日均收入</div>
          <div class="content1">
            {{indexTopArray.averageInCome}}
            <span>万元</span>
          </div>
        </div>
      </div>
      <div class="ju-col-2-6">
        <div class="grid-content vh">
          <div class="title">今日收入</div>
          <div class="content1">
            {{indexTopArray.todayInCome}}
            <span>万元</span>
          </div>
        </div>
      </div>
      <div class="ju-col-2-6">
        <div class="grid-content vh">
          <div class="title">总C02减排量</div>
          <div class="content1">
            {{indexTopArray.allReduceCO2}}
            <span>t</span>
          </div>
        </div>
      </div>
      <div class="ju-col-2-6">
        <div class="grid-content vh">
          <div class="title">总节煤量</div>
          <div class="content1">
            {{indexTopArray.allReduceCoal}}
            <span>t</span>
          </div>
        </div>
      </div>
      <div class="ju-col-2-6">
        <div class="grid-content vh">
          <div class="title">日均CO2减排量</div>
          <div class="content1">
            {{indexTopArray.averageReduceCO2}}
            <span>t</span>
          </div>
        </div>
      </div>
      <div class="ju-col-2-6">
        <div class="grid-content vh">
          <div class="title">日均节煤量</div>
          <div class="content1">
            {{indexTopArray.averageReduceCoal}}
            <span>t</span>
          </div>
        </div>
      </div>
    </div>
    <el-row :gutter="20" class="bt-row">
      <el-col :span="8">
        <div class="grid-content h440">
          <div class="title" style="padding-top: 8px;">电站信息</div>
          <div class="content1 h441">
            <el-form ref="form" :inline="true" :model="form" style="margin-top: 6px;">
              <el-form-item label="电表名称：" class="lable-name">
                <el-select v-model="name">
                  <el-option value="01号电表">01号电表</el-option>
                  <el-option value="02号电表">02号电表</el-option>
                </el-select>
              </el-form-item>
              <el-form-item class="fl_r">
                <el-button type="primary" @click="getAmmeterData()"  round>查询</el-button>
              </el-form-item>
                
            </el-form>
            
            <el-table v-loading="loading" :data="ammeterData"  height="97%"  class="ammeter-table" :header-cell-style="{color:'#fff'}">
              <el-table-column prop="name" label="电表名称"> </el-table-column>
              <el-table-column prop="ammeter" label="电表输出值"> </el-table-column>
              <el-table-column prop="createTime" label="采集时间"> </el-table-column>
            </el-table>
          </div>
        </div>
        <div class="grid-content mt20 h440">
          <div class="echarts" ref="echarts1"></div>
          
        </div>
      </el-col>
      <el-col :span="16">
        <div class="grid-content vh h900">
          <div id="allmap"></div>
        </div>
      </el-col>
    </el-row>
    <div class="screen-full" @click="handleFullScreen">
      <img src="../../assets/images/full.png" v-if="!fullscreen" class="img-full">
      <img src="../../assets/images/exit.png" v-else class="img-exit">
    </div>
    <Fault/>
  </div>
</template>

<script>
import ECharts from "echarts";
import { getStationAllAndAverage,getStationMonthPower,getAmmeterData } from "@/api/Home/Home";
import { getStationDetail } from "@/api/Station/Station";
import Fault from "./Fault";
const AMap = window.AMap;
export default {
  components: {
    Fault: Fault,
    
  },
  name: "Home",
  data: function() {
    return {
      fullscreen:document.fullscreenElement || document.mozFullScreenElement || document.webkitFullscreenElement || document.fullScreen || document.mozFullScreen || document.webkitIsFullScreen,
      tiphide: false,
      indexTopArray: [],
      myChart1: {},
      dataList1:[],
      typeName:"",
      mapData:[],
      map: null,
      startIcon: null,
      marker: null,
      content:"",
      infoWindow: null,
      form:{
        name:"",
        station:1
      },
      ammeterData:[{name:"1723"}],
      loading: true,
      name:""
    };
  },
  created(){
    window.getDetail=this.getDetail;
  },
  mounted() {
    let _that=this;
    //窗口或框架被调整大小时发生
    window.onresize = function() {
        _that.fullscreen=!_that.fullscreen
    }
    this.indexTop();
    this.initECharts()
    this.getEchart1()
    this.getStationDetail()
    this.getAmmeterData()
  },
  methods: {
    indexTop() {
      getStationAllAndAverage().then(data => {
        if (data.successful) {
          this.indexTopArray = data.resultValue;
          
        } 
      });
    },
    
    initECharts() {
      let echarts = require("echarts");
      this.myChart1 = echarts.init(this.$refs["echarts1"]);
    },
    
    getStationDetail() {
      getStationDetail().then(data => {
        if (data.successful) {
          this.mapData = data.resultValue;
          this.initMap(this.mapData);
        } else {
          this.$message.error(data.resultHint);
        }
      });
    },  
    
    
    // 加载列表数据
    getAmmeterData() {
      var self=this;
      this.form.name = this.name.slice(0,2);
      getAmmeterData(this.form).then(data => {
        if (data.successful) {
          self.ammeterData = data.resultValue;
          self.loading = false;
        } else {
          self.loading = false;
          self.$message.error(data.resultHint);
        }
      });
      
    },
      
    initMap(mapData){
      
      this.map = new AMap.Map("allmap", {
        resizeEnable: true, //窗口大小调整
        center: [mapData.lon, mapData.lat],
        zoom: 10,
      });
      
      // 创建一个 Icon
     this.startIcon = new AMap.Icon({
         // 图标尺寸
         size: new AMap.Size(120, 120),
         // 图标的取图地址
         image: require('../../assets/images/marker-red.png'),
         // 图标所用图片大小
         //imageSize: new AMap.Size(135, 40),
         // 图标取图偏移量
         imageOffset: new AMap.Pixel(-2, -1)
     });
      
      this.marker = new AMap.Marker({
        position: [mapData.lon, mapData.lat], 
        icon: this.startIcon,
        map: this.map,  
      })
      
      //初始化信窗-显示位置
      this.infoWindow = new AMap.InfoWindow({offset: new AMap.Pixel(0, -30)});
      if(mapData.status == 0){
        mapData.status ="运行中"
      }else if(mapData.status == 1){
        mapData.status ="建设中"
      }else if(mapData.status == 2){
        mapData.status ="未开工"
      }else{
        mapData.status ="维修中"
      }
      
      //创建标注
      this.marker.content =
        "<h4 style='background:#dbf2fd'>" +
        mapData.name +
        "</h4>" +
        "<p>装机容量：" +
        mapData.installCapacity +
        "MWp</p>" +
        "<p>年度合同发电量：" +
        mapData.contractPower +
        "KWh</p>" +
        "<p>并网时间：" +
        mapData.netTime +
        "</p>" +
        "<p>电站状态：" +
        mapData.status +
        "</p>"+
        '</div>' +"<input  type='button' class='btn' value='电站详细数据' onclick='getDetail()'/>" +'</div>';
      this.marker.on('mouseover', this.markerClick);
      //this.marker.on('mouseout', this.markerOver);
      
      
      
    },
    
    getDetail(){
      this.$router.push({
        path: "/home/detail",
       
      });
    },
    
    //鼠标移动到点上显示信息窗体
    markerClick(e) {
     this.infoWindow.setContent(e.target.content);
     this.infoWindow.open(this.map, e.target.getPosition());
    },
    
    //鼠标移走关闭信息窗体
    markerOver(e) {
     this.infoWindow.close(this.map, e.target.getPosition());
    },
   
    getEchart1() {
      getStationMonthPower().then(data => {
        if (data.successful && !!data.resultValue) {
          this.dataList1 = data.resultValue;
          this.echart1(this.dataList1);
        } else {
          this.$message.error(data.resultHint);
        }
      })
    },
    
    echart1(list) {
      let dataName = [];
      let data1 = [];
      let data2 = [];
      dataName.push(list.stationInfo.name);
      data1.push(list.allKWh);
      data2.push(list.powerRatio);
      let option = {
          title: {
              text: "本月发电量/发电效率完成比",
              top: 20,
              left: 20,
              textStyle: {
                  color: "#fff",
                  fontWeight: 'normal',
              }
          },
          tooltip: {
              trigger: "axis",
              axisPointer: {
                  type: "line",
                  lineStyle: {
                      type: "dashed",
                      color: "#d2dde7"
                  }
              }
          },
          
          grid: {
              top: "20%",
              left: 30,
              right: 20,
              bottom: "2%",
              containLabel: true
          },
          legend: {
              icon: "circle",
              itemWidth: 9,
              itemHeight: 9,
              itemGap: 13,
              data: ["发电量", "发电效率"],
              right: "4%",
              top: 23,
              textStyle: {
                  fontSize: 12,
                  color: "#fff"
              }
          },
          xAxis: {
              type: 'category',
              data: dataName,
              triggerEvent: true,
              boundaryGap: false,
              splitLine: {
                  show: false
              },
              axisLine: {
                  show: true,
                  lineStyle: {
                      color: "#d2dde7"
                  }
              },
              axisLabel: {
                  show: true,
                  //rotate: 40,
                  //margin: 15,
                  textStyle: {
                      color: "#fff",
                      fontSize: 14,
                      fontWeight: "normal",
                  },
                  formatter: function (params) {
                      var index = 10;
                      var newstr = '';
                      for (let i = 0; i < params.length; i += index) {
                          var tmp = params.substring(i, i + index);
                          newstr += tmp + '\n';
                      }
                      if (newstr.length > 5)
                          return newstr.substring(0, 5) + '...';
                      else
                          return '\n' + newstr
                  }
              },
              axisTick: {
                  show: false
              },
              axisPointer: {
                  triggerTooltip: true
              }
          },
          yAxis: [{
              type: "value",
              axisLine: {
                  show: false,
                  lineStyle: {
                      color: "#bac8d5"
                  }
              },
              axisTick: {
                  show: false
              },
              splitLine: {
                  lineStyle: {
                      color: "#d2dde7"
                  }
              },
              axisLabel: {
                  color: "#bac8d5",
                  formatter: "{value}"
              }
          }, {
              type: "value",
              axisLine: {
                  show: false,
                  lineStyle: {
                      color: "#bac8d5"
                  }
              },
              axisTick: {
                  show: false
              },
              splitLine: {
                  show: false,
                  lineStyle: {
                      color: "#d2dde7"
                  }
              },
              axisLabel: {
                  color: "#bac8d5",
                  formatter: "{value}"
              }
          }],
          series: [
              {
                  name: "发电量",
                  type: "line",
                  data: data1,
                  smooth: true,
                  symbol: "emptyCircle",
                  lineStyle: {
                      normal: {
                          width: 3
                      }
                  },
                  areaStyle: {
                      normal: {
                          color: new ECharts.graphic.LinearGradient(
                              0,
                              0,
                              0,
                              1,
                              [
                                  {
                                      offset: 0,
                                      color: "#2c7bed"
                                  },
                                  {
                                      offset: 1,
                                      color: "rgba(255,255,255, .2)"
                                  }
                              ],
                              false
                          ),
                          shadowColor: "rgba(0, 0, 0, 0.1)",
                          shadowBlur: 10
                      }
                  },
                  itemStyle: {
                      normal: {
                          color: "#2c7bed"
                      }
                  }
              },
              {
                  name: "发电效率",
                  type: "line",
                  data: data2,
                  smooth: true,
                  symbol: "emptyCircle",
                  lineStyle: {
                      normal: {
                          width: 3
                      }
                  },
                  areaStyle: {
                      normal: {
                          color: new ECharts.graphic.LinearGradient(
                              0,
                              0,
                              0,
                              1,
                              [
                                  {
                                      offset: 0.2,
                                      color: "#31c5ea"
                                  },
                                  {
                                      offset: 1,
                                      color: "rgba(255,255,255, .2)"
                                  }
                              ],
                              false
                          ),
                          shadowColor: "rgba(0, 0, 0, 0.1)",
                          shadowBlur: 10
                      }
                  },
                  itemStyle: {
                      normal: {
                          color: "#31c5ea"
                      }
                  },
                  yAxisIndex: 1
              }
          ]
      };
      this.myChart1.setOption(option);
      
    },
    
    
    
    handleFullScreen:function(){
      let element = document.documentElement;
      var main = document.getElementById('common-right')
      if (this.fullscreen) {
        //退出全屏
        if (document.exitFullscreen) {
         
          document.exitFullscreen();
          
        } else if (document.webkitCancelFullScreen) {
          document.webkitCancelFullScreen();
         } else if (document.mozCancelFullScreen) {
          document.mozCancelFullScreen();
        } else if (document.msExitFullscreen) {
          document.msExitFullscreen();
        }else if (document.webkitExitFullscreen) {
          document.webkitExitFullscreen();
        }
        
        main.style.width = ""
 
      } else {
        //全屏
        if (element.requestFullscreen) {
          element.requestFullscreen();
        } else if (element.webkitRequestFullScreen) {
          element.webkitRequestFullScreen();
        } else if (element.mozRequestFullScreen) {
          element.mozRequestFullScreen();
        } else if (element.msRequestFullscreen) {
          element.msRequestFullscreen();
        }
        
        main.style.width = "100%"
        
        
      }
    },
       
    
  }
};
</script>

<style scoped>

.echarts {
  width: 100%;
  height: 100%;
}
.vh {
  overflow: hidden;
}
#allmap {
  width: 100%;
  height: 100%;
}
.bt-row {
  padding: 20px 0 0;
}
.mt20 {
  margin-top: 20px;
}
[class*="ju-col-"] {
  float: left;
  -webkit-box-sizing: border-box;
  box-sizing: border-box;
}
.ju-row {
  margin: 0 -10px;
  position: relative;
  -webkit-box-sizing: border-box;
  box-sizing: border-box;
}
.ju-col-2-6 {
  padding: 0 10px;
  width: 11.11%;
}
.ju-row:after,
.ju-row:before {
  content: "";
  display: table;
}
.ju-row:after {
  clear: both;
}
.grid-content {
  position: relative;
  background: #082540;
  min-height: 92px;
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
  bottom: 0;
}
.ju-col-2-6:nth-child(1) .grid-content:before,
.ju-col-2-6:nth-child(2) .grid-content:before {
  background: #51b8f9;
}
.ju-col-2-6:nth-child(3) .grid-content:before,
.ju-col-2-6:nth-child(4) .grid-content:before,
.ju-col-2-6:nth-child(5) .grid-content:before {
  background: #ff6b6b;
}
.ju-col-2-6:nth-child(6) .grid-content:before,
.ju-col-2-6:nth-child(7) .grid-content:before,
.ju-col-2-6:nth-child(8) .grid-content:before,
.ju-col-2-6:nth-child(9) .grid-content:before {
  background: #6be1be;
}
.ju-row .grid-content > div {
  margin-top: 3px;
  line-height: 27px;
}
.title {
  padding-left: 15px;
  font-size: 16px;
  color: #fff;
}

.content1 {
  padding-left: 15px;
  color: #fff;
  font-size: 20px;
}
.content1 span {
  display: block;
  font-size: 14px;
}

.h440 {
  height: 440px;
}

.h441 {
  height: 300px;
  min-height: 200px;
}
.h900 {
  height: 900px;
}

.screen-full{
    position: fixed;
    bottom: 0;
    right: 0;
    z-index: 99;
    width: 79px;
    height: 78px;
    cursor: pointer;
}

.screen-full img{
    width: 100%;
}

.img-exit{
    opacity:0.7;
}
.img-exit:hover{
    opacity: 1;
}
/*最外层透明*/
/deep/ .el-table, /deep/ .el-table__expanded-cell{
  background-color: transparent;
}
/* 表格内背景颜色 */
/deep/ .el-table th,
/deep/ .el-table tr,
/deep/ .el-table td {
  background-color: transparent;
}

/* 表格鼠标悬停时单元行背景色 */
/deep/ .el-table tbody tr:hover>td { background-color: black } 


@media (max-width: 1400px) {
  .h440 {
    height:330px;
  }
  .h900 {
    height: 680px;
  }
 
}


</style>
<style>
 .lable-name .el-input__inner{
   border-radius: 20px;
   background-color: #000000;
   border-color: #000000;
   width:100%;
 } 

.lable-name .el-form-item__label{
  color: #fff;
}
 
.ammeter-table {
  width: 98%;
  height: 95%;
  background: #082540 !important;
  color: #fff;
}
// 去掉表格单元格边框
.ammeter-table th{
    border:none;
  }
.ammeter-table td,.ammeter-table th.is-leaf {
  border:none;
}
// 表格最外边框
.ammeter-table, .el-table--group{
  border: none;
}
// 头部边框
.ammeter-table thead tr {
  border-top: 1px solid #EBEEF5;
  /* border-right: none; */
}
.ammeter-table thead tr th.is-leaf{
  border-top: 1px solid #EBEEF5;
  
}
.ammeter-table thead tr th:nth-last-of-type(2){
  border-top: 1px solid #EBEEF5;
}
// 表格最外层边框-底部边框
.el-table--border::after, .el-table--group::after{
  width: 0;
}
.ammeter-table::before{
  width: 0;
}
.ammeter-table .el-table__fixed-right::before,.el-table__fixed::before{
  width: 0;
}
</style>


<template>
  <el-calendar>
       <!-- 这里使用的是 2.5 slot 语法，对于新项目请使用 2.6 slot 语法-->
       <template
           v-slot:dateCell="data">
           <p> <!--这里原本有动态绑定的class，去掉-->
              {{ data.day.split('-').slice(1).join('-') }}<br /> {{dealMyDate(data.day)}}
           </p>
       </template>
  </el-calendar>
</template> 
 
 
<script>
import { getManageList} from "@/api/Inspection/InspectionPoint";
export default {
    data() {
        return {
           resDate :[],
            
        }
    },
    
    mounted(){
      this.getData()
      window.onresize = () => {
        return (() => {
          this.setDialogWidth();
        })();
      };
    },
    
    methods:{
      
      setDialogWidth() {
        var val = document.body.clientWidth;
        const def = 1200; // 默认宽度
        if (val > def) {
          this.dialogWidth = "40%";
        } else {
          this.dialogWidth = "500px";
        }
      },
      
      getData(){
        getManageList().then((data) =>{
          if (data.successful) {
            this.resDate = data.resultValue;
          } else {
            this.$message.error(data.resultHint);
          }
        });
      },
      
      
      dealMyDate(value){
        for (var i in this.resDate){
          let str = "";
          if(value == i){
            this.resDate[i].forEach(item => {
              if(item.status == 0){
                item.status ="未巡检"
              }else if(item.status == 1){
                item.status ="巡检中"
              }else if(item.status == 2){
                item.status ="已巡检"
              }else{
                item.status ="未完成"
              }
              str = str + item.name + "," + item.status;
            })
            return str;
          }
        }
        return "";
      },
      
   
    }
}
</script>


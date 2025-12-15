<template>
<div>
  <el-row :gutter="20">
    <el-col :span="5">
      <Left/>
    </el-col>
    <el-col :span="11">
      <Centre/>
    </el-col>
    <el-col :span="8">
      <Right/>
    </el-col>
  </el-row>
  <Bottom />
  <div class="screen-full" @click="handleFullScreen">
    <img src="../../assets/images/full.png" v-if="!fullscreen" class="img-full">
    <img src="../../assets/images/exit.png" v-else class="img-exit">
  </div>
  <Fault/>
</div>
</template>
<script>
import Left from "./Left";
import Centre from "./Centre";
import Right from "./Right";
import Bottom from "./Bottom";
import Fault from "./Fault";
export default {
  components: {
    Fault: Fault,
    Left: Left,
    Centre: Centre,
    Right: Right,
    Bottom: Bottom
  },
  data() {
    return {
      name: "",
      content: [],
      fullscreen:document.fullscreenElement || document.mozFullScreenElement || document.webkitFullscreenElement || document.fullScreen || document.mozFullScreen || document.webkitIsFullScreen,
      
    };
  },
  mounted() {
    let _that=this;
    //窗口或框架被调整大小时发生
    window.onresize = function() {
        _that.fullscreen=!_that.fullscreen
    }
  },
  
  methods: {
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
       
  },
  
};
</script>
<style scoped>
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
</style>


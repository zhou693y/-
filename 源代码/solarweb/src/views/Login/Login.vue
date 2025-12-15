<template>
  <div class="login">
    <div class="top_logo">
      <img src="../../assets/images/logo.png">
    </div>
    <!-- 登录框区域 -->
    <div class="form_box login-area" >
      <el-form
        :model="loginForm"
        status-icon
        :rules="rules"
        ref="loginForm">
        <el-row type="flex">
          <el-col :span="24" align="center">
            <img src="../../assets/images/login_title.png" style="padding-bottom:40px ;" />
          </el-col>
        </el-row>
        <el-row type="flex" justify="center" :gutter="20">
          <el-col :span="2" align="right">
            <img src="../../assets/images/user-icon.png" style="margin-top: 3px"/>
          </el-col>
          <el-col :span="8">
            <el-form-item prop="name" class="input2">
              <div class="input3">
                <el-input   v-model="loginForm.name" placeholder="请输入用户名" maxlength="20">
                </el-input>
              </div>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row type="flex">
          <el-col :span="24" align="center">
            <img src="../../assets/images/login-line.png" height="1" width="40%"/>
          </el-col>
        </el-row>
        <el-row type="flex" justify="center" style="margin-top: 30px" :gutter="20">
          <el-col :span="2" align="right">
            <img src="../../assets/images/pwd-icon.png" style="margin-top: 3px"/>
          </el-col>
          <el-col :span="8">
            <el-form-item prop="password" class="input2">
              <div class="input3">
                <el-input 
                  type="password"
                  v-model="loginForm.password"
                  placeholder="请输入密码"
                  maxlength="16"
                ></el-input>
              </div>  
            </el-form-item>
          </el-col>
        </el-row>
        <el-row type="flex">
          <el-col :span="24" align="center">
            <img src="../../assets/images/login-line.png" height="1" width="40%"/>
          </el-col>
        </el-row>
        <el-form-item align="center" style="margin-top: 40px" class="input2">
          <el-button
            type="primary"
            @click="submitForm('loginForm')" class="login-button">登 录
          </el-button>
        </el-form-item>
      </el-form>
    </div>
    <!-- 底部区域 -->
    <div class="login-footer">
      <span>青岛xxx科技股份有限公司</span>
    </div>
  </div>
</template>
<script>
import { login } from "@/api/Login/Login";
export default {
  data() {
    return {
      loginForm: {
        name: "",
        password: "",
      },
      rules: {
        name: [
          { required: true, message: "请输入登陆账号", trigger: "blur" }
        ],
        password: [
          { required: true, message: "请输入登陆密码", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    window.addEventListener('keydown', this.handkeyCode)//开启监听键盘按下事件
  },
  destroyed(){
    window.removeEventListener('keydown',this.handkeyCode,false);
  },
  methods: {
    handkeyCode(e) {
      let key = null;
      if (window.event === undefined) {
        key = e.keyCode;
      } else {
        key = window.event.keyCode;
      }
      if (key === 13) {
        this.submitForm('loginForm');//登录事件
      }
    },
    submitForm(formName) {
      this.$refs[formName].validate(valid => {
        if (valid) {
          login(this.loginForm).then(data => {
            if(data.successful){
              localStorage.setItem('userName', data.resultValue.name)
              localStorage.setItem('userId', data.resultValue.id)
              localStorage.setItem('userMenu', JSON.stringify(data.resultValue.menuList))
              let authList = data.resultValue.authList;
              let auth = [];
              for(let i = 0;i < authList.length;i++){
                auth.push(authList[i].code);
              }
              localStorage.setItem('userAuth', JSON.stringify(auth))
              this.$router.push("/home");
            } else {
              this.$message.error(data.resultHint);
            }
          });
        } else {
          console.log("error submit!!");
          return false;
        }
      });
    },
    resetForm(formName) {
      this.$refs[formName].resetFields();
    }
  }
};
</script>
<style>
.input2{
  margin-bottom: 1px;
}

.login{
  height:100%;
  overflow: hidden;
  background: url('../../assets/images/login.jpg') no-repeat;
  background-size: 100% 100%;
}
.top_logo{
  margin-top: 40px;
  margin-left: 35px;
}

.login-area{
  padding-top: 90px;
  width: 60%;
  margin-left:600px;
}

.login-footer {
 width: 100%;
 text-align: center;
 color: #ffffff;
 font-size: 15px;
 margin-top: 150px;
}

.input3 .el-input .el-input__inner{
 background: transparent;
 border: 0;
 color: #f0f0f0;
}
.login-button{
  background: #049adb;
  border-color: #049adb;
  width: 40%;
}
</style>

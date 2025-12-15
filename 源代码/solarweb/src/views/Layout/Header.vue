<template>
  <header class="common-head" v-bind:class="{ w100: isMenuCollapsed }" id="common-head">
    <div class="menu-bar" v-on:click="toggleLeftMenuBar">
      <i class="icon icon-menuBar"></i>
    </div>
    
    <div class="fr setting">
      <el-dropdown class="set-icon" @command="handleCommand">
        <span class="el-dropdown-link">
          <img src="@/assets/images/user.png" class="head_img">
          <span>{{userName}}</span>
          <i class="el-icon-caret-bottom el-icon--right"></i>
        </span>
        <el-dropdown-menu slot="dropdown">
          <el-dropdown-item icon="el-icon-lock" command="P-EDIT">密码修改</el-dropdown-item>
          <el-dropdown-item icon="el-icon-close" command="LOGOUT">退出</el-dropdown-item>
        </el-dropdown-menu>
      </el-dropdown>
    </div>
    <el-dialog title="密码修改" :append-to-body="true"
               :visible.sync="dialogPwdEdit" :width="dialogWidth" center
               :show-close="false" :close-on-click-modal="false">
      <el-form :model="pwdEditForm" status-icon :rules="rules" ref="pwdEditForm" label-width="100px" class="demo-ruleForm">
        <el-form-item label="原密码" prop="oldPassword" required>
          <el-input type="password" v-model="pwdEditForm.oldPassword" autocomplete="off" show-password maxlength="16"></el-input>
        </el-form-item>
        <el-form-item label="新密码" prop="newPassword" required>
          <el-input type="password" v-model="pwdEditForm.newPassword" autocomplete="off" show-password maxlength="16"></el-input>
        </el-form-item>
        <el-form-item label="确认密码" prop="confirmPassword" required>
          <el-input type="password" v-model="pwdEditForm.confirmPassword" autocomplete="off" show-password maxlength="16"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submitForm('pwdEditForm')">确认修改</el-button>
          <el-button @click="cancelForm('pwdEditForm')">取消</el-button>
        </el-form-item>
      </el-form>
    </el-dialog>
  </header>

</template>
<script>
  import { changePassword,loginOut } from "@/api/User/User";
export default {
  name: "Header",
  data() {

    let validateOldPass = (rule, value, callback) => {
      if (value === '') {
        callback(new Error('请输入原密码'));
      } else {
        callback();
      }
    };
    
    let validatePass = (rule, value, callback) => {
      if (value === '') {
        callback(new Error('请输入新密码'));
      } else {
        if (this.pwdEditForm.confirmPassword !== '') {
          this.$refs.pwdEditForm.validateField('confirmPassword');
        }
        callback();
      }
    };
    let validatePass2 = (rule, value, callback) => {
      if (value === '') {
        callback(new Error('请再次输入确认密码'));
      } else if (value !== this.pwdEditForm.newPassword) {
        callback(new Error('两次输入密码不一致!'));
      } else {
        callback();
      }
    };
    return {
      userName: '',
      dialogPwdEdit:false,
      pwdEditForm: {
        oldPassword: '',
        newPassword: '',
        confirmPassword: '',
      },
      rules: {
        oldPassword: [
          { validator: validateOldPass, trigger: 'blur' }
        ],
        newPassword: [
          { min: 6, max: 16, message: '密码必须为6-16位', trigger: 'blur' },
          { validator: validatePass, trigger: 'blur' }
        ],
        confirmPassword: [
          { validator: validatePass2, trigger: 'blur' }
        ]
      },
      dialogWidth: "30%",
    };
  },
  computed: {
    isMenuCollapsed: function() {
      return this.$store.getters["menu/isMenuCollapsed"];
    }
  },
  mounted() {
    this.userName = localStorage.getItem('userName');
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
        this.dialogWidth = "30%";
      } else {
        this.dialogWidth = "300px";
      }
    },

    toggleLeftMenuBar: function() {
      this.$store.commit("menu/toggleMenu");
    },
    logOut: function() {
      loginOut();
      this.$router.push("/login");
      window.sessionStorage.removeItem("breadcrumb");
    },
    
    //密码修改提交的方法
    submitForm(formName) {
      this.$refs[formName].validate((valid) => {
        if (valid) {
          changePassword(this.pwdEditForm).then(data => {
            if(data.successful){
                this.$message({
                  message: '密码修改成功，请重新登录！',
                  type: 'success'
                });
              this.dialogPwdEdit = false;
              this.cancelForm('pwdEditForm');
            } else {
              this.$message.error(data.resultHint);
            }
          });
        } else {
          return false;
        }
      });
    },
    cancelForm(formName){
      this.$refs[formName].resetFields();
      this.dialogPwdEdit=false;
    },
    //菜单=点击触发的方法
    handleCommand:function(cmd){
      if(cmd=='LOGOUT'){
        this.logOut();
      }else{
        this.dialogPwdEdit=true;
      }
    }
  }
};
</script>
<style scoped>
.common-head{
  background: url('../../assets/images/top_bg1.png') no-repeat;
  background-size: cover;
}

 .el-dropdown-link {
   cursor: pointer;
   color: white;
   font-size: 13px;
 }

.logo{
  height: 18px;
  margin-top: 18px;
}
.el-dropdown-link{
  display: flex;
  align-items: center;
}
.head_img{
  margin-right: 10px;
  height: 18px;
}
.ic_right{
  height: 7px;
  margin-left: 7px;
}
.el-breadcrumb{
  line-height: 54px;
  float: left;
}
.message {
  position: relative;
  margin: 0;
}
.mes-icon {
  width: 55px;
  height: 55px;
  text-align: center;
  line-height: 55px;
  display: inline-block;
  cursor: pointer;
  position: relative;
  user-select: none;
}

.mes-icon em {
  font-style: normal;
  line-height: 18px;
  color: #fff;
  font-size: 12px;
  background: #ef370c;
  position: absolute;
  top: 8px;
  left: 26px;
  border-radius: 9px;
  padding: 0 6px;
}
.message-list {
  position: absolute;
  top: 54px;
  right: -45px;
  width: 450px;
  background: #fff;
  border: #dbdbdb 1px solid;
}

.message-list ul::-webkit-scrollbar {
  width: 6px;
}

.message-list ul::-webkit-scrollbar-button {
  display: none;
}

.message-list ul::-webkit-scrollbar-thumb {
  background: #dbdbdb;
}

.message-list:before {
  position: absolute;
  content: "";
  top: -12px;
  right: 60px;
  width: 21px;
  height: 15px;
  background: url("../../assets/images/icon.png") no-repeat;
  background-position: -90px -441px;
  z-index: 100;
}

.message-list ul {
  max-height: 400px;
  overflow-y: auto;
}

.message-list li {
  border-bottom: #dbdbdb 1px solid;
  padding: 12px 20px;
  line-height: 24px;
  cursor: default;
  position: relative;
}
.message-list li span {
  position: absolute;
  right: 10px;
  top: 12px;
  cursor: pointer;
  display: inline-block;
  width: 24px;
  text-align: center;
}
.message-list li:last-child {
  border-bottom: none;
}

.message-list li .title {
  color: #357de0;
  margin-bottom: 5px;
  font-size: 16px;
}

.message-list li .time {
  color: #cecece;
  margin-top: 5px;
}

.message-list li .type {
  width: 50px;
  height: 50px;
  float: left;
  margin-right: 15px;
  border-radius: 50%;
  text-indent: -100px;
  background: url("../../assets/images/icon.png") no-repeat;
}

.message-list li .type1 {
  background-position: -407px -220px;
}

.message-list li .type2 {
  background-position: -407px -275px;
}

.message-list li .type3 {
  background-position: -407px -55px;
}

.message-list li .type4 {
  background-position: -407px -110px;
}

.message-list li .type5 {
  background-position: -407px -165px;
}

.message-list li .type6 {
  background-position: -407px 0px;
}
.breadcrumb {
  font-size: 14px;
  margin: 15px 0;
  float: left;
  cursor: pointer;
}
.setting {
  position: relative;
  margin-right: 20px;
}
.setting .set-icon {
  width: auto;
  height: 55px;
  text-align: center;
  line-height: 55px;
  display: inline-block;
  cursor: pointer;
  position: relative;
  user-select: none;
}
.setting .set-icon em {
  font-style: normal;
  line-height: 18px;
  color: #fff;
  font-size: 12px;
  background: #ef370c;
  position: absolute;
  top: 8px;
  left: 26px;
  border-radius: 9px;
  padding: 0 6px;
}
.set-list {
  width: 200px;
  background: #fff;
  position: absolute;
  top: 54px;
  right: 0px;
  border: #dbdbdb 1px solid;
  padding: 15px 0;
  border-radius: 0 0 6px 6px;
}
.set-list li {
  padding: 0 30px;
  line-height: 40px;
}
.set-list li:first-child {
  border-bottom: #ececec 1px solid;
}
.set-list li:first-child em {
  margin-left: 5px;
  font-style: normal;
  display: inline-block;
  padding: 0 5px;
  line-height: 12px;
  color: #fff;
  background-color: #977663ff;
  font-size: 10px;
  border-radius: 2px;
}
.set-list li a {
  color: #0d0d0d;
}
</style>


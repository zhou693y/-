<template>
  <div>
    <el-form ref="form" :inline="true" :model="form">
      <el-form-item label="角色名称：">
        <el-input v-model="form.name" maxlength="20"></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="getRoleData(0)" icon="el-icon-search">查询</el-button>
      </el-form-item>
      <el-form-item class="fl_r">
        <el-button type="primary" @click="add()" icon="el-icon-plus" >新增角色</el-button>
      </el-form-item>
    </el-form>
    <el-table v-loading="loading" 
              :data="roleData.list" border stripe>
      <el-table-column type="index" label="#">
      </el-table-column>
      <el-table-column prop="name" label="角色名称" >
      </el-table-column>
      <el-table-column prop="memo" label="备注" >
      </el-table-column>
      <el-table-column fixed="right" label="操作" width="150">
        <template slot-scope="scope">
            <el-button type="text" size="small" @click="detail(scope.row.id,scope.row.name)">详情</el-button>
          <el-divider direction="vertical"></el-divider>
          <el-dropdown trigger="click" size="small">
            <span class="el-dropdown-link">更多<i class="el-icon-arrow-down el-icon--right"></i></span>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item>
                <el-button type="text" size="small" @click="edit(scope.row.id)" >编辑</el-button>
              </el-dropdown-item>
              <el-dropdown-item>
                <el-button type="text" size="small" @click="delRole(scope.row.id)">删除</el-button>
              </el-dropdown-item>
              <el-dropdown-item>
                <el-button type="text" size="small" @click="limit(scope.row.id)">权限设置</el-button>
              </el-dropdown-item>

            </el-dropdown-menu>
          </el-dropdown>
        </template>
      </el-table-column>
    </el-table>
    <!-- 页尾 -->
    <pager :pageIndex.sync="form.page" :pageSize.sync="form.limit" :totalItemCount="form.total"
       @change="getRoleData"></pager>

    <el-dialog :title="editBtn?'编辑角色':'新增角色'" :append-to-body="true" 
      :visible.sync="dialogAdd" :width="dialogWidth" center
      :show-close="false" :close-on-click-modal="false" :close-on-press-escape="false">
      <div>
        <el-form class="add_form" label-width="30%" ref="addForm" :rules="rules" :model="addForm">
            <el-form-item label="角色名称：" prop="name">
                <el-input v-model="addForm.name"></el-input>
            </el-form-item>
            <el-form-item label="备注：" prop="memo">
                <el-input type="textarea" v-model="addForm.memo"></el-input>
            </el-form-item>
        </el-form>
      </div>

      <span slot="footer" class="dialog-footer">
          <el-button @click="closeDialog">取 消</el-button>
        <el-button type="primary" @click="confirmAdd">确 定</el-button>
      </span>
    </el-dialog>

    <el-dialog :append-to-body="true" title="权限" :visible.sync="dialogVisible"
               :width="dialogWidth" center :show-close="false" :close-on-click-modal="false">
      <el-table
        ref="authTable"
        :data="limitData"
        row-key="id"
        border
        default-expand-all
        :tree-props="{children: 'menuList', hasChildren: 'hasChildren'}"
        :default-sort = "{prop: 'menuOrder', order: 'ascending'}"
        @select-all="handleSelectAll"
        @select="handleSelectOne"
        @select-chanage="handleSelectAllChange">
        <el-table-column type="selection" width="40"></el-table-column>
        <el-table-column prop="name" label="菜单" width="160"></el-table-column>
        <el-table-column label="按钮权限">
          <template slot-scope="scope">
            <el-checkbox-group v-model="roleAuth">
              <el-checkbox v-for="ite in scope.row.authList" :label="ite.id" :key="ite.id" 
                           @change="checked=>ckboxChange(checked,ite.id,ite.parentId)">
                {{ ite.name }}
              </el-checkbox>
            </el-checkbox-group>
          </template>
        </el-table-column>
      </el-table>
      <div slot="footer" class="dialog-footer">
        <el-button @click="cancelLimit">取 消</el-button>
        <el-button type="primary" @click="confirmLimit">确 定</el-button>
      </div>
    </el-dialog>
    <RoleDetail ref="RoleDetail"></RoleDetail>
  </div>
</template>
<script>
import Pager from "@/components/Pager";
import RoleDetail from "@/views/BaseData/RoleDetail";
import { pageByParamRole, delRole, getRole,saveEntity, assignAuth } from "@/api/Role/Role";
import {  getAuthByRole  } from "@/api/Authority/Authority";

export default {
  components: {
    Pager,
    RoleDetail
  },
  data() {
    return {
      form: {
        name: "",
        memo:"",
        page: 1,
        limit: 10,
        total: 0,
      },
      roleData: {},
      showEnable: 0,
      selectedArr: [],
      dialogAdd: false,
      addForm: {},
      editBtn: false,
      editId: '',
      limitData: [],
      roleAuth:[],
      roleMenuSelection:[],
      dialogVisible: false,
      roleId: "",
      roleDetailVisible:false,
      rules: {
        name:[{ required: true, message: '请输入角色名称', trigger: 'blur' }],
      },
      loading:true,
      dialogWidth: "60%",
    };
  },
  mounted() {
    this.getRoleData();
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
        this.dialogWidth = "60%";
      } else {
        this.dialogWidth = "600px";
      }
    },
    //关闭弹框，取消表单验证
    closeDialog(){
      this.dialogAdd = false;
      this.$refs.addForm.resetFields()
    },
    // 列表查询
    getRoleData(searchType) {
      if(searchType == 0){
        this.form.page = 1;
      }
      pageByParamRole(this.form).then(data => {
        if (data.successful) {
          this.roleData = data.resultValue;
          if(this.roleData.list.length==0){
              this.form.page = 1;
          } else {
              this.form.page = Number(data.resultValue.page);
          }
          this.form.limit = Number(data.resultValue.limit);
          this.form.total = Number(data.resultValue.total);
          this.loading = false;
        } else {
          this.loading = false;
          this.$message.error(data.resultHint);
        }
      });
    },
    // 删除一个
    delRole(id) {
      this.$confirm("确认删除吗", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      })
        .then(() => {
          delRole(id).then(data => {
            if (data.successful) {
              this.$message({
                type: "success",
                message: "删除成功!"
              });
              this.getRoleData();
            } else {
              this.$message.error(data.resultHint);
            }
          });
        })
        .catch(() => {
          this.$message({
            type: "info",
            message: "已取消删除"
          });
        });
    },
    
    
    // 新增角色
    add(){
      this.dialogAdd = true;
      this.editBtn = false;
      this.addForm = {}
    },
    // 新增确认
    confirmAdd() {
      this.$refs["addForm"].validate(valid => {
        if (valid) {
          saveEntity(this.addForm).then(data=>{
            if(data.successful){
              if(this.editBtn) {
                this.$message({
                  type: "success",
                  message: "编辑成功!"
                });
              } else {
                this.$message({
                  type: "success",
                  message: "新增成功!"
                });
              }
              this.getRoleData();
              this.dialogAdd = false;
            } else {
              this.$message.error(data.resultHint);
            }
          })
        }
      });
    },
    // 编辑
    edit(id){
      this.dialogAdd = true;
      this.editBtn = true;
      getRole(id).then(data=>{
        if(data.successful) {
          this.addForm = data.resultValue;
        } else {
          this.$message.error(data.resultHint);
        }
      })
    },
    // 权限
    limit(id){
      this.roleId = id;
      this.dialogVisible = true;
      // 获取当前角色已有权限
      getAuthByRole(id).then(data=>{
        if(data.successful){
          let rs=data.resultValue;
          let checkIds = rs.roleMenuList;
          if(checkIds!==undefined&&checkIds!==null){
            checkIds.forEach(item=>{
              this.roleAuth.push(item.id);
            })
          }
          this.limitData = rs.menuTree;
          this.$nextTick(()=>{
            this.limitData.forEach(row => {
              if (this.roleAuth.indexOf(row.id) >=0) {
                row.isChecked=true;
                this.$refs.authTable.toggleRowSelection(row,true);
              }else{
                row.isChecked=false;
                this.$refs.authTable.toggleRowSelection(row,false);
              }
              if(row.menuList){
                row.menuList.forEach(child=>{
                  if (this.roleAuth.indexOf(child.id)>=0) {
                    child.isChecked=true;
                    this.$refs.authTable.toggleRowSelection(child,true);
                  }else{
                    child.isChecked=false;
                    this.$refs.authTable.toggleRowSelection(child,false);
                  }
                })
              }
            })
          })
        } else {
          this.$message.error(data.resultHint);
        }
      })
      
    },
    // 取消分配权限
    cancelLimit(){
      this.limitData = [];
      this.roleAuth = [];
      this.dialogVisible = false;
    },
    // 分配权限确认
    confirmLimit(){

      let obj = {
        authIds: this.roleAuth,
        roleId: this.roleId
      }
      assignAuth(obj).then(data=>{
        if(data.successful){
          this.$message({
              type: 'success',
              message: '分配权限成功!'
          });
          this.limitData = [];
          this.dialogVisible = false;
        } else {
          this.$message.error(data.resultHint);
        }
      })
    },

    handleSelectAllChange(val){

    },
    //全选按钮
    handleSelectAll(selection) {
      let checked=false;
      let hasChecked=false;
      let hashUnChecked=false;
      this.limitData.map(item=>{
        if(!hasChecked){
          if(item.isChecked){
            hasChecked=true;
          }
        }
        if(!hashUnChecked)
          if(!item.isChecked){
            hashUnChecked=true;
          }
      });
      if((hasChecked&&hashUnChecked)){
        //需要选中  
        checked=false;
      }else{
        if(!hasChecked){
          checked=false;
        }else
          checked=true;
      }
      //使用$ref获取注册的子组件信息，用data获取所有行，并用map函数遍历行
      this.$refs.authTable.data.map((items) => {
        //有子菜单的父菜单
        if (items.menuList) {
          this.commonSelectPart(items,checked);
        }
        else{
          //没有子菜单的父菜单
          if (!checked) {
            items.isChecked = true;
            //把菜单权限加入进来
            if(this.roleAuth.indexOf(items.id)==-1){
              this.roleAuth.push(items.id)
            }
            //让所有的按钮也全部选中
            if(items.authList){
              items.authList.map((it) => {
                if(this.roleAuth.indexOf(it.id)==-1){
                  this.roleAuth.push(it.id)
                }
              });
            }
            
          } else {
            //把菜单权限移除进来
            if(this.roleAuth.indexOf(items.id)>=0){
              this.roleAuth.splice(this.roleAuth.indexOf(items.id), 1);
            }
            items.isChecked = false;
            //让所有的按钮也全部选中
            if(items.authList){
            items.authList.map((it) => {
              if(this.roleAuth.indexOf(it.id)>=0){
                this.roleAuth.splice(this.roleAuth.indexOf(it.id), 1);
              }
            });
            }
          }
        }
      });
    },
    
    //全选和单选的部分共通内容
    commonSelectPart(items,checked){
      //若遍历出来的行未选中
      if (!checked) {
        //把菜单权限加入进来
        if(this.roleAuth.indexOf(items.id)==-1){
          this.roleAuth.push(items.id)
        }
        this.$refs.authTable.toggleRowSelection(items, true); //行变为选中状态
        items.isChecked = true; //更新标志参数
        items.menuList.map((item) => { //遍历子节点并改变状态与标志参数
          this.$refs.authTable.toggleRowSelection(item, true);
          item.isChecked = true;
          //把子菜单权限加入进来
          if(this.roleAuth.indexOf(item.id)==-1){
            this.roleAuth.push(item.id)
          }
          //让所有的按钮也全部选中
          if(item.authList){
            item.authList.map((it) => {
              if(this.roleAuth.indexOf(it.id)==-1){
                this.roleAuth.push(it.id)
              }
            });
          }
          
        });
      }
      else {
        //选中状态同理-要进行反选
        //把菜单权限移除进来
        if(this.roleAuth.indexOf(items.id)>=0){
          this.roleAuth.splice(this.roleAuth.indexOf(items.id), 1);
        }
        this.$refs.authTable.toggleRowSelection(items, false);
        items.isChecked = false;
        items.menuList.map((item) => {
          this.$refs.authTable.toggleRowSelection(item, false);
          item.isChecked = false;
          //把菜单权限移除进来
          if(this.roleAuth.indexOf(item.id)>=0){
            this.roleAuth.splice(this.roleAuth.indexOf(item.id), 1);
          }
          //让按钮权限取消
          if(item.authList){
            item.authList.map((it) => {
              if(this.roleAuth.indexOf(it.id)>=0){
                this.roleAuth.splice(this.roleAuth.indexOf(it.id), 1);
              }
            
            });
          }
          
        });
      }
    },
    //单行选择
    handleSelectOne(selection,row) {
      if (row.menuList) {
        this.commonSelectPart(row,row.isChecked);
      }
      else{
        if (!row.isChecked) {
          
            this.$refs.authTable.toggleRowSelection(row, true); //行变为选中状态
            row.isChecked = true;
            //把菜单权限加入进来
            if(this.roleAuth.indexOf(row.id)==-1){
              this.roleAuth.push(row.id)
            }
            //让所有的按钮也全部选中
            if(row.authList){
              row.authList.map((it) => {
                if(this.roleAuth.indexOf(it.id)==-1){
                  this.roleAuth.push(it.id)
                }
              });
            }
            
          //选中父节点
          if(row.parentId){
            this.limitData.map(item=>{
              if(item.id==row.parentId){
                this.$refs.authTable.toggleRowSelection(item, true); //行变为选中状态
                item.isChecked = true;
                //把菜单权限加入进来
                if(this.roleAuth.indexOf(item.id)==-1){
                  this.roleAuth.push(item.id)
                }
              }
            });
          }
        } else {
          this.$refs.authTable.toggleRowSelection(row, false); //行变为选中状态
          row.isChecked = false;
          //把菜单权限移除进来
          if(this.roleAuth.indexOf(row.id)>=0){
            this.roleAuth.splice(this.roleAuth.indexOf(row.id), 1);
          }
          //让按钮权限取消
          if(row.authList){
            row.authList.map((it) => {
              if(this.roleAuth.indexOf(it.id)>-1)
                this.roleAuth.splice(this.roleAuth.indexOf(it.id),1);
            });
          }
          

        }
      }
    },

    //单个checkbox选择事件
    ckboxChange(checked,id,parentId){
      if(checked){
        if(this.roleAuth.indexOf(id)==-1){
          this.roleAuth.push(id);
        }
        this.limitData.map(item=>{
          let temp;
          if(item.menuList) {
            item.menuList.map(it => {
              if (it.id == parentId) {
                this.$refs.authTable.toggleRowSelection(it, true); //行变为选中状态
                it.isChecked = true;
                if(this.roleAuth.indexOf(it.id)==-1){
                  this.roleAuth.push(it.id);
                }
                temp = it;
                return;
              }
            })
            if (temp) {
              if (item.id == temp.parentId) {
                this.$refs.authTable.toggleRowSelection(item, true); //行变为选中状态
                item.isChecked = true;
                if(this.roleAuth.indexOf(item.id)==-1){
                  this.roleAuth.push(item.id);
                }
                return;
              }
            }
          }else{
            if (item.id == parentId) {
              this.$refs.authTable.toggleRowSelection(item, true); //行变为选中状态
              item.isChecked = true;
              if(this.roleAuth.indexOf(item.id)==-1){
                this.roleAuth.push(item.id);
              }
          }
          }
        });
      }
      else{
        if(this.roleAuth.indexOf(id)>=0){
          this.roleAuth.splice(this.roleAuth.indexOf(id),1);
        }
      }
    },
  
    detail(id,name){
      this.$refs.RoleDetail.showDialog(id,name)
      
    }
  }
};
</script>

<style scoped>
.el-dialog .el-input {
  width: 300px;
}
 .el-dropdown-link {
   cursor: pointer;
   color: #409EFF;
   font-size: 12px;
 }
</style>


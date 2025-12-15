<template>
  <el-dialog
    :visible="visible"
    :modal="true"
    :width="dialogWidth"
    :title="name"
    center
    :show-close="false"
    :close-on-click-modal="false"
  >
    <el-table
      ref="authTable"
      :data="limitData"
      row-key="id"
      border
      default-expand-all
      :tree-props="{ children: 'menuList', hasChildren: 'hasChildren' }"
    >
      <el-table-column
        type="selection"
        width="40"
        :selectable="selectable"
      ></el-table-column>
      <el-table-column
        prop="name"
        label="菜单"
        width="160"
      ></el-table-column>
      <el-table-column label="按钮权限">
        <template slot-scope="scope">
          <el-checkbox-group v-model="roleAuth">
            <el-checkbox
              v-for="ite in scope.row.authList"
              :label="ite.id"
              :key="ite.id"
              disabled
            >
              {{ ite.name }}
            </el-checkbox>
          </el-checkbox-group>
        </template>
      </el-table-column>
    </el-table>
    <div slot="footer" class="dialog-footer">
      <el-button @click="cancelLimit">取 消</el-button>
    </div>
  </el-dialog>
</template>
<style scoped>
/deep/ .el-table__header-wrapper .el-checkbox {
  display: none;
}
</style>
<script>
import { getAuthByRole } from "@/api/Authority/Authority";
export default {
  name: "RoleDetail",
  data() {
    return {
      roleId: 0,
      name: "",
      roleAuth: [],
      limitData: [],
      visible: false,
      dialogWidth: "65%",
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
        this.dialogWidth = "65%";
      } else {
        this.dialogWidth = "650px";
      }
    },
    showDialog(id, name) {
      this.name = name + "-" + "角色权限详情";
      this.visible = true;
      this.loadData(id);
    },
    // 权限
    loadData(id) {
      // 获取当前角色已有权限
      getAuthByRole(id).then((data) => {
        if (data.successful) {
          let rs = data.resultValue;
          let checkIds = rs.roleMenuList;
          if (checkIds !== undefined && checkIds !== null) {
            checkIds.forEach((item) => {
              this.roleAuth.push(item.id);
            });
          }
          this.limitData = rs.menuTree;
          this.$nextTick(() => {
            this.limitData.forEach((row) => {
              if (this.roleAuth.indexOf(row.id) >= 0) {
                row.isChecked = true;
                this.$refs.authTable.toggleRowSelection(row, true);
              } else {
                row.isChecked = false;
                this.$refs.authTable.toggleRowSelection(row, false);
              }
              if (row.menuList) {
                row.menuList.forEach((child) => {
                  if (this.roleAuth.indexOf(child.id) >= 0) {
                    child.isChecked = true;
                    this.$refs.authTable.toggleRowSelection(child, true);
                  } else {
                    child.isChecked = false;
                    this.$refs.authTable.toggleRowSelection(child, false);
                  }
                });
              }
            });
          });
        } else {
          this.$message.error(data.resultHint);
        }
      });
    },
    selectable(row, index) {
      return false;
    },
    cancelLimit() {
      this.roleId = 0;
      this.name = "";
      this.roleAuth = [];
      this.limitData = [];
      // 关闭弹窗，触发父组件修改visible值
      this.$emit("close");
      this.visible = false;
    },
  },
};
</script>


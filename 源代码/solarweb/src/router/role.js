export default {
  router: [{
    path: "/role",
    component: resolve => require(['@/views/BaseData/Role'], resolve),
    name: "role",
    meta: {
      title: "角色管理"
    }
  }, ]
}

export default {
    router: [{
      path: "/user",
      component: resolve => require(['@/views/BaseData/User'], resolve),
      name:"user",
      meta: { title:"用户管理" }
    }]
  }

export default {
    router: [{
      path: "/log",
      component: resolve => require(['@/views/BaseData/Log'], resolve),
      name: "log",
      meta: {
        title: "日志管理"
      }
    }, ]
}

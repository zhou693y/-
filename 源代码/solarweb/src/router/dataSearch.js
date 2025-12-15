export default {
  router: [
    {
      path: "/dataSearch/lossSearch",
      component: resolve => require(['@/views/DataSearch/LossSearch'], resolve),
      name: "home",
      meta: {title: "损失发电量查询"}
    },
    {
      path: "/dataSearch/exception",
      component: resolve => require(['@/views/DataSearch/Exception'], resolve),
      name: "home",
      meta: {title: "阈值异常列表"}
    }
  ]
}

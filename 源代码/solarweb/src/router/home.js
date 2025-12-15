export default {
    router: [{
        path: "/home",
        component: resolve => require(['@/views/Home/Home'], resolve),
        name: "home",
        meta: { title: "首页" }
    },
    {
        path: "/home/detail",
        component: resolve => require(['@/views/Home/Detail'], resolve),
        name: "detail",
        meta: { title: "电站详细数据" }
    },
    
    ]
}

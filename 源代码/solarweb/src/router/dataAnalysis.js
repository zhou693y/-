export default {
  router: [
    {
      path: "/dataAnalysis/stationKWhStatistics",
      component: resolve => require(['@/views/DataAnalysis/StationKWhStatistics'], resolve),
      name: "stationKWhStatistics",
      meta: {title: "电站发电量统计"}
    },
    {
      path: "/dataAnalysis/deviceKWhStatistic",
      component: resolve => require(['@/views/DataAnalysis/DeviceKWhStatistic'], resolve),
      name: "deviceKWhStatistic",
      meta: {title: "设备发电量统计"}
    },
    {
      path: "/dataAnalysis/lossKWhStatistics",
      component: resolve => require(['@/views/DataAnalysis/LossKWhStatistics'], resolve),
      name: "lossKWhStatistics",
      meta: {title: "损失发电量统计"}
    },
    {
      path: "/dataAnalysis/meterInvertersCompare",
      component: resolve => require(['@/views/DataAnalysis/MeterInvertersCompare'], resolve),
      name: "meterInvertersCompare",
      meta: {title: "电表逆变器发电量对比"}
    },
    {
      path: "/dataAnalysis/forecastActualKWhCompare",
      component: resolve => require(['@/views/DataAnalysis/ForecastActualKWhCompare'], resolve),
      name: "forecastActualKWhCompare",
      meta: {title: "预计实际发电量对比"}
    },
    {
      path: "/dataAnalysis/inverterDiscreteRate",
      component: resolve => require(['@/views/DataAnalysis/InverterDiscreteRate'], resolve),
      name: "inverterDiscreteRate",
      meta: {title: "逆变器离散率分析"}
    },
    {
      path: "/dataAnalysis/convergenceBoxDiscreteRate",
      component: resolve => require(['@/views/DataAnalysis/ConvergenceBoxDiscreteRate'], resolve),
      name: "convergenceBoxDiscreteRate",
      meta: {title: "汇流箱离散率分析"}
    }
  ]
}

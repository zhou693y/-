import request from '../../utils/request'

const baseUrl = (process.env.NODE_ENV === "development" ? "/api" : "") + "/statistics"


/**
 * 电站发电量统计查询
 */
export function getStationKWhPage(data){
  return request({
    url: baseUrl + "/station",
    method: "post",
    data: data
  })
}

/**
 * 设备发电量统计查询
 */
export function getDeviceKWhPage(data){
  return request({
    url: baseUrl + "/device",
    method: "post",
    data: data
  })
}

/**
 * 损失发电量统计查询
 */
export function getLossKWhPage(data){
  return request({
    url: baseUrl + "/lossKwh",
    method: "post",
    data: data
  })
}

/**
 * 电表逆变器发电量对比查询
 */
export function getMeterInverterPage(data){
  return request({
    url: (process.env.NODE_ENV === "development" ? "/api" : "") + "/compared/ammeterInverter",
    method: "post",
    data: data
  })
}

/**
 * 预计实际发电量对比查询
 */
export function getForecastActualKWhPage(data){
  return request({
    url: (process.env.NODE_ENV === "development" ? "/api" : "") + "/compared/predictReality",
    method: "post",
    data: data
  })
}

/**
 * 逆变器离散率分析查询
 */
export function getInverterDiscretePage(data){
  return request({
    url: (process.env.NODE_ENV === "development" ? "/api" : "") + "/disperse/inverter",
    method: "post",
    data: data
  })
}

/**
 * 汇流箱离散率分析查询
 */
export function getBoxDiscretePage(data){
  return request({
    url: (process.env.NODE_ENV === "development" ? "/api" : "") + "/disperse/combinerBox",
    method: "post",
    data: data
  })
}

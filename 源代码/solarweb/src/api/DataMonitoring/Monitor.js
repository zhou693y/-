import request from '../../utils/request'

const baseUrl = (process.env.NODE_ENV === "development" ? "/api" : "") + "/monitor"




/**
 * 设备实时数据查询
 */

export function getHistoryData(data) {
  return request({
    url: baseUrl + "/historyData",
    method: "post",
    data: data
  })
}

/**
 * 电站发电量查询
 */

export function getStationPowerData(data) {
  return request({
    url: baseUrl + "/stationPower",
    method: "post",
    data: data
  })
}

/**
 * 逆变器实时数据监控查询
 */

export function getInverterData() {
  return request({
    url: baseUrl + "/inverter",
    method: "get",
  })
}

/**
 * 电表实时数据监控查询
 */

export function getMeterData() {
  return request({
    url: baseUrl + "/meter",
    method: "get",
  })
}

/**
 * 汇流箱实时数据监控查询
 */

export function getCombinerBoxData() {
  return request({
    url: baseUrl + "/combinerBox",
    method: "get",
    
  })
}










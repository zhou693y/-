import request from '../../utils/request'

const baseUrl = (process.env.NODE_ENV === "development" ? "/api" : "") + "/factory"



/**
 * 获取设备厂商列表信息
 */

export function pageByParam(data){
  return request({
    url: baseUrl + "/pageByParam",
    method: "post",
    data: data
  })
}

/**
 * 获取设备厂商列表信息-不分页
 */

export function factoryList(data){
  return request({
    url: baseUrl + "/factoryList",
    method: "get",
    data: data
  })
}

/**
 * 设备厂商信息保存
 */
export function save(data) {
  return request({
    url: baseUrl + "/save",
    method: "post",
    data: data
  })
}

/**
 * 设备厂商信息详情
 */
export function getFactory(id) {
  return request({
    url: baseUrl + `/detail/${id}`,
    method: "get",
  })
}

/**
 *  设备厂商信息删除
 */
export function delFactory(id) {
  return request({
    url: baseUrl + `/delete/${id}`,
    method: "get",
  })
}

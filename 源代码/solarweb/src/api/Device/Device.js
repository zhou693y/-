import request from '../../utils/request'

const baseUrl = (process.env.NODE_ENV === "development" ? "/api" : "/") + "/device"



/**
 * 获取设备列表信息
 */

export function pageByParam(data){
  return request({
    url: baseUrl + "/pageByParam",
    method: "post",
    data: data
  })
}

/**
 * 设备厂商保存
 */
export function save(data) {
  return request({
    url: baseUrl + "/save",
    method: "post",
    data: data
  })
}

/**
 * 设备详情
 */
export function getDevice(id) {
  return request({
    url: baseUrl + `/detail/${id}`,
    method: "get",
  })
}

/**
 *  设备信息删除
 */
export function delDevice(id) {
  return request({
    url: baseUrl + `/delete/${id}`,
    method: "get",
  })
}

/**
 *  根据设备类型查询设备列表
 */
export function getDeviceListByType(type) {
  return request({
    url: baseUrl + `/deviceByType/${type}`,
    method: "get",
  })
}

/**
 *  获取设备列表
 */
export function getDeviceList() {
  return request({
    url: baseUrl + `/deviceList`,
    method: "get",
  })
}



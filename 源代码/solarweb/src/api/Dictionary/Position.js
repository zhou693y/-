import request from '../../utils/request'

const baseUrl = (process.env.NODE_ENV === "development" ? "/api" : "") + "/dictionary"



/**
 * 获取省信息
 */
export function provinces() {
  return request({
    url: baseUrl + "/provinceList",
    method: "get",
  })
}

/**
 * 获取市信息
 */
export function city(provinceId) {
  return request({
    url: baseUrl + `/cityList/${provinceId}`,
    method: "get",
  })
}

/**
 * 获取区县信息
 */
export function area(cityId) {
  return request({
    url: baseUrl + `/areaList/${cityId}`,
    method: "get",
  })
}



import request from '../../utils/request'

const baseUrl = (process.env.NODE_ENV === "development" ? "/api" : "") + "/threshold"


/**
 * 阈值分页查询
 */
export function pageByParam(data) {
  return request({
    url: baseUrl + "/pageByParam",
    method: "post",
    data: data
  })
}


/**
 * 获取阈值详细信息
 */

export function getDetail(id){
  return request({
    url:baseUrl+`/detail/${id}`,
    method:"get",
  })
}


/**
 * 阈值保存
 */
export function save(data) {
  return request({
    url: baseUrl + "/save",
    method: "post",
    data: data
  })
}







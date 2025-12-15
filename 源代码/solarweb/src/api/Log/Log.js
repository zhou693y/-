import request from '../../utils/request'

const baseUrl = (process.env.NODE_ENV === "development" ? "/api" : "") + "/log"



/**
 * 获取操作日志信息
 */

export function pageByParam(data){
  return request({
    url: baseUrl + "/pageByParam",
    method: "post",
    data: data
  })
}

/**
 * 日志详情
 */
export function getLog(id){
  return request({
    url:baseUrl+`/detail/${id}`,
    method:"get",
  })
}

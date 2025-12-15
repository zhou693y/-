import request from '../../utils/request'

const baseUrl = (process.env.NODE_ENV === "development" ? "/api" : "") + "/workerOrder"


/**
 * 故障工单分页查询
 */
export function pageByParam(data) {
  return request({
    url: baseUrl + "/pageByParam",
    method: "post",
    data: data
  })
}


/**
 * 获取故障工单详细信息
 */

export function getDetail(id){
  return request({
    url:baseUrl+`/detail/${id}`,
    method:"get",
  })
}


/**
 * 故障工单保存
 */
export function save(data) {
  return request({
    url: baseUrl + "/save",
    method: "post",
    data: data
  })
}

/**
 *  故障工单删除
 */
export function del(id) {
  return request({
    url: baseUrl + `/delete/${id}`,
    method: "get",
  })
}


/**
 * 故障工单处理
 */
export function handle(data) {
  return request({
    url: baseUrl + "/handle",
    method: "post",
    data: data
  })
}





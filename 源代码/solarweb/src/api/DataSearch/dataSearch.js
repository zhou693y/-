import request from '../../utils/request'

const baseUrl = (process.env.NODE_ENV === "development" ? "/api" : "") + "/lossKWh"


/**
 * 损失发电量查询
 */
export function getLossPage(data){
  return request({
    url: baseUrl + "/pageByParam",
    method: "post",
    data: data
  })
}

/**
 * 损失发电量详情查询
 */
export function getLossDetail(id){
  return request({
    url: baseUrl + `/detail/${id}`,
    method: "get"
  })
}

/**
 * 损失发电量修改
 */
export function updateLoss(data){
  return request({
    url: baseUrl + "/update",
    method: "post",
    data: data
  })
}

/**
 * 阈值异常查询
 */
export function getExceptionPage(data){
  return request({
    url: (process.env.NODE_ENV === "development" ? "/api" : "") + "/fault/pageByParam",
    method: "post",
    data: data
  })
}

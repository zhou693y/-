import request from '../../utils/request'

const baseUrl = (process.env.NODE_ENV === "development" ? "/api" : "") + "/inspectionPlan"


/**
 * 巡检计划分页查询
 */
export function pageByParam(data) {
  return request({
    url: baseUrl + "/pageByParam",
    method: "post",
    data: data
  })
}


/**
 * 获取巡检计划详细信息
 */

export function getDetail(id){
  return request({
    url:baseUrl+`/detail/${id}`,
    method:"get",
  })
}


/**
 * 巡检计划保存
 */
export function save(data) {
  return request({
    url: baseUrl + "/save",
    method: "post",
    data: data
  })
}

/**
 *  巡检计划删除
 */
export function del(id) {
  return request({
    url: baseUrl + `/delete/${id}`,
    method: "get",
  })
}

/**
 * 查看巡检计划详细信息
 */

export function getView(id){
  return request({
    url:baseUrl+`/view/${id}`,
    method:"get",
  })
}






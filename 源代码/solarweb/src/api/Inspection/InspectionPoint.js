import request from '../../utils/request'

const baseUrl = (process.env.NODE_ENV === "development" ? "/api" : "") + "/inspectionPoint/point"
const baseUrl2 =(process.env.NODE_ENV === "development" ? "/api" : "") + "/inspection"
const baseUrl3 =(process.env.NODE_ENV === "development" ? "/api" : "") + "/inspectionPoint"
/**
 * 巡检点分页查询
 */
export function pageByParam(data) {
  return request({
    url: baseUrl + "/pageByParam",
    method: "post",
    data: data
  })
}


/**
 * 获取巡检点详细信息
 */

export function getDetail(id){
  return request({
    url:baseUrl+`/detail/${id}`,
    method:"get",
  })
}


/**
 * 巡检点保存
 */
export function save(data) {
  return request({
    url: baseUrl + "/save",
    method: "post",
    data: data
  })
}

/**
 *  巡检点删除
 */
export function del(id) {
  return request({
    url: baseUrl + `/delete/${id}`,
    method: "get",
  })
}



/**
 *  根据巡检项目类型获取巡检内容列表
 */
export function getItemListByProject(projectId) {
  return request({
    url: baseUrl2 + `/itemList/${projectId}`,
    method: "get",
  })
}

/**
 *  获取巡检项目列表
 */
export function getProjectList() {
  return request({
    url: baseUrl2 + `/projectList`,
    method: "get",
  })
}

/**
 *  获取巡检点列表
 */
export function getPointList() {
  return request({
    url: baseUrl3 + `/pointList`,
    method: "get",
  })
}

/**
 *  获取巡检进度列表
 */
export function getManageList() {
  return request({
    url: baseUrl2 + `/manageList`,
    method: "get",
  })
}

/**
 * 巡检点详细信息
 */

export function getInfo(id){
  return request({
    url:baseUrl+`/view/${id}`,
    method:"get",
  })
}





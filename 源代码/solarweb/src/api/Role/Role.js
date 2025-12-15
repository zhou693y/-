import request from '../../utils/request'

const baseUrl = (process.env.NODE_ENV === "development" ? "/api" : "") + "/role"

/**
 * 角色分页查询
 */
export function pageByParamRole(data) {
  return request({
    url: baseUrl + "/pageByParam",
    method: "post",
    data: data
  })
}

/**
 * 角色信息列表
 */
export function roleList() {
  return request({
    url: baseUrl + `/roleList`,
    method: "get",
  })
}

/**
 * 角色信息删除单个
 */
export function delRole(id) {
  return request({
    url: baseUrl + `/delete/${id}`,
    method: "get",
  })
}

/**
 * 角色信息启用单个
 */
export function enableRole(id) {
  return request({
    url: baseUrl + `/enableRole/${id}`,
    method: "get",
  })
}

/**
 * 角色信息详情
 */
export function getRole(id) {
  return request({
    url: baseUrl + `/detail/${id}`,
    method: "get",
  })
}

/**
 * 角色信息禁用单个
 */
export function unEnableRole(id) {
  return request({
    url: baseUrl + `/unEnableRole/${id}`,
    method: "get",
  })
}

/**
 * 获取用户角色
 */
export function getRoleByUserId(id){
  return request({
    url:baseUrl + `/getRoleByUser/${id}`,
    method:"get",
  })
}

/**
 * 角色信息进行新增/修改
 */
export function saveEntity(data) {
  return request({
    url: baseUrl + "/save",
    method: "post",
    data: data
  })
}

/**
 * 角色分配权限
 */
export function assignAuth(data) {
  return request({
    url: baseUrl + "/assignAuth",
    method: "post",
    data: data
  })
}



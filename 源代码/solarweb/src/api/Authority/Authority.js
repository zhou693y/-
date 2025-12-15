import request from '../../utils/request'

const baseUrl = (process.env.NODE_ENV === "development" ? (process.env.NODE_ENV === "development" ? "/api" : "") + "" : "") + "/auth"

/**
 * 权限删除
 */
export function delAuth(id) {
    return request({
      url: baseUrl + `/delAuth/${id}`,
      method: "get",
    })
}

/**
 *  权限分页查询
 */
export function pageByParam(data) {
    return request({
      url: baseUrl + "/pageByParam",
      method: "post",
      data: data
    })
}

/**
 * 权限信息详情
 */
export function getAuth(id) {
    return request({
      url: baseUrl + `/getAuth/${id}`,
      method: "get",
    })
}
/**
 *  权限信息保存
 */
export function saveEntity(data) {
    return request({
      url: baseUrl + "/saveEntity",
      method: "post",
      data: data
    })
}

/**
 * 角色关联权限获取列表
 */
export function authList() {
  return request({
    url: baseUrl + `/authList`,
    method: "get",
  })
}

/**
 * 根据角色id获取权限
 */
export function getAuthByRole(roleId) {
  return request({
    url: baseUrl + `/getAuthByRole/${roleId}`,
    method: "get",
  })
}


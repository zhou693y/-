import request from '../../utils/request'

const baseUrl = (process.env.NODE_ENV === "development" ? "/api" : "") + "/user"

/**
 * 用户分配角色
 */
export function assignRole(data) {
  return request({
    url: baseUrl + "/assignRole",
    method: "post",
    data: data
  })
}

/**
 * 修改密码
 */
export function changePassword(data) {
  return request({
    url: baseUrl + "/changePassword",
    method: "post",
    data: data
  })
}

/**
 * 退出
 */
export function loginOut() {
  return request({
    url: baseUrl + "/loginOut",
    method: "get"
  })
}

/**
 *  用户信息删除
 */
export function delUser(id) {
  return request({
    url: baseUrl + `/delete/${id}`,
    method: "get",
  })
}



/**
 * 用户信息详情
 */
export function getUser(id) {
  return request({
    url: baseUrl + `/detail/${id}`,
    method: "get",
  })
}

/**
 * 用户取消角色
 */
export function lostRole(data) {
  return request({
    url: baseUrl + "/lostRole",
    method: "post",
    data: data
  })
}

/**
 * 用户信息分页查询
 */
export function pageByParam(data) {
  return request({
    url: baseUrl + "/pageByParam",
    method: "post",
    data: data
  })
}

/**
 * 用户信息保存
 */
export function save(data) {
  return request({
    url: baseUrl + "/save",
    method: "post",
    data: data
  })
}


/**
 * 获取用户列表
 */
export function getUserList() {
  return request({
    url: baseUrl + "/userList",
    method: "get",
  })
}




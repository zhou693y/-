import request from '../../utils/request'

const baseUrl = (process.env.NODE_ENV === "development" ? "/api" : "") + "/experience"

/**
 * 获取经验列表信息
 */

export function pageByParam(data){
    return request({
      url: baseUrl + "/pageByParam",
      method: "post",
      data: data
    })
  }
  
  /**
   * 经验保存
   */
  export function save(data) {
    return request({
      url: baseUrl + "/save",
      method: "post",
      data: data
    })
  }
  
  /**
   * 经验详情
   */
  export function getExperience(id) {
    return request({
      url: baseUrl + `/detail/${id}`,
      method: "get",
    })
  }
  
  /**
   *  经验信息删除
   */
  export function delExperience(id) {
    return request({
      url: baseUrl + `/delete/${id}`,
      method: "get",
    })
  }

  /**
 * 上传
 */
export function upload(data) {
    return request({
      url: (process.env.NODE_ENV === "development" ? "/api" : "") + "/minio/upload",
      method: "post",
      data: data
    })
  }

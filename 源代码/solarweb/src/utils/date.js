/**
 * 获取当天零点
 *
 * */
export function getCurrentTimeZone() {
    let date = new Date(new Date().setHours(0, 0, 0, 0)),
    Y = date.getFullYear(),
    M = (date.getMonth() + 1 < 10 ? '0' + (date.getMonth() + 1) : date.getMonth() + 1),
    D = (date.getDate() < 10 ? '0' + (date.getDate()) : date.getDate()),
    h = (date.getHours() < 10 ? '0' + (date.getHours()) : date.getHours()),
    m = (date.getMinutes() < 10 ? '0' + (date.getMinutes()) : date.getMinutes()),
    s = (date.getSeconds() < 10 ? '0' + (date.getSeconds()) : date.getSeconds());
  return Y + "-" + M + "-" + D + " " + h + ":" + m + ":" + s;
}

/**
 * 获取当前时间字符串
 *
 * */
export function getCurrentTime() {
  let date = new Date(),
    Y = date.getFullYear(),
    M = (date.getMonth() + 1 < 10 ? '0' + (date.getMonth() + 1) : date.getMonth() + 1),
    D = (date.getDate() < 10 ? '0' + (date.getDate()) : date.getDate()),
    h = (date.getHours() < 10 ? '0' + (date.getHours()) : date.getHours()),
    m = (date.getMinutes() < 10 ? '0' + (date.getMinutes()) : date.getMinutes()),
    s = (date.getSeconds() < 10 ? '0' + (date.getSeconds()) : date.getSeconds());
  return Y + "-" + M + "-" + D + " " + h + ":" + m + ":" + s;
}

export function getCurrentDate() {
  let date = new Date(),
    Y = date.getFullYear(),
    M = (date.getMonth() + 1 < 10 ? '0' + (date.getMonth() + 1) : date.getMonth() + 1),
    D = (date.getDate() < 10 ? '0' + (date.getDate()) : date.getDate())
    
  return Y + "-" + M + "-" + D;
}


/**
 * 获取传入日期所在月份
 * 返回格式: YYYY-mm
 * */
export function getCurrentMonthIssue(date) {
  let month = parseInt(date.getMonth() + 1);
  if (month < 10) {
    month = '0' + month
  }
  return date.getFullYear() + "-" + month;
}


/**
 * 获取当前月的第一天
 * 返回格式: YYYY-mm-dd
 *    例子: 当日为: 2020-11-27
 *      返回日期为: 2020-11-01
 * */
export function getCurrentMonthFirstDay() {
  let date = new Date();
  date.setDate(1);
  let month = parseInt(date.getMonth() + 1);
  let day = date.getDate();
  if (month < 10) {
    month = '0' + month
  }
  if (day < 10) {
    day = '0' + day
  }
  return date.getFullYear() + '-' + month + '-' + day;
}

/**
 * 判断两个日期是否相差不超过一个月(一个月按31天计算)
 * */
export function compareGTOneMonth(startDate,endDate) {
  let date1 = new Date(startDate);
  let date2 = new Date(endDate);
  let oneMonth = 1000*3600*24*31;
  return date2.getTime() - date1.getTime() >= oneMonth;
}

/**
 * 排序
 * */
export function sortByDateAsc(obj1,obj2) {
  return new Date(obj1.time) - new Date(obj2.time);
}

/**
 * 排序
 * */
export function sortByLossDateAsc(obj1,obj2) {
  return new Date(obj1.lossDate) - new Date(obj2.lossDate);
}

/**
 * 排序
 * */
export function sortByNameAsc(obj1,obj2) {
  return (obj1.combinerBox > obj2.combinerBox) ? 1 : (obj1.combinerBox < obj2.combinerBox) ? -1 : 0;
}

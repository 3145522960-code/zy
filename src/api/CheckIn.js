import request from '@/utils/request'

// 查询健康打卡列表
export function listCheckIn(query) {
  return request({
    url: '/system/CheckIn/list',
    method: 'get',
    params: query
  })
}

// 查询健康打卡详细
export function getCheckIn(id) {
  return request({
    url: '/system/CheckIn/' + id,
    method: 'get'
  })
}

// 新增健康打卡
export function addCheckIn(data) {
  return request({
    url: '/system/CheckIn',
    method: 'post',
    data: data
  })
}

// 修改健康打卡
export function updateCheckIn(data) {
  return request({
    url: '/system/CheckIn',
    method: 'put',
    data: data
  })
}

// 删除健康打卡
export function delCheckIn(id) {
  return request({
    url: '/system/CheckIn/' + id,
    method: 'delete'
  })
}

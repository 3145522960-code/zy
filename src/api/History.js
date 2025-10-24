import request from '@/utils/request'

// 查询浏览记录列表
export function listHistory(query) {
  return request({
    url: '/system/History/list',
    method: 'get',
    params: query
  })
}

// 查询浏览记录详细
export function getHistory(id) {
  return request({
    url: '/system/History/' + id,
    method: 'get'
  })
}

// 新增浏览记录
export function addHistory(data) {
  return request({
    url: '/system/History',
    method: 'post',
    data: data
  })
}

// 修改浏览记录
export function updateHistory(data) {
  return request({
    url: '/system/History',
    method: 'put',
    data: data
  })
}

// 删除浏览记录
export function delHistory(id) {
  return request({
    url: '/system/History/' + id,
    method: 'delete'
  })
}

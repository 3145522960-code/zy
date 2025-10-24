import request from '@/utils/request'

// 查询测评问卷问题列表
export function listQuestion(query) {
  return request({
    url: '/system/Question/list',
    method: 'get',
    params: query
  })
}

// 查询测评问卷问题详细
export function getQuestion(id) {
  return request({
    url: '/system/Question/' + id,
    method: 'get'
  })
}

// 新增测评问卷问题
export function addQuestion(data) {
  return request({
    url: '/system/Question',
    method: 'post',
    data: data
  })
}

// 修改测评问卷问题
export function updateQuestion(data) {
  return request({
    url: '/system/Question',
    method: 'put',
    data: data
  })
}

// 删除测评问卷问题
export function delQuestion(id) {
  return request({
    url: '/system/Question/' + id,
    method: 'delete'
  })
}

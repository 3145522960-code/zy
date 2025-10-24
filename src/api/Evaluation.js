import request from '@/utils/request'

// 查询体质测评列表
export function listEvaluation(query) {
  return request({
    url: '/system/Evaluation/list',
    method: 'get',
    params: query
  })
}

// 查询体质测评详细
export function getEvaluation(id) {
  return request({
    url: '/system/Evaluation/' + id,
    method: 'get'
  })
}

// 新增体质测评
export function addEvaluation(data) {
  return request({
    url: '/system/Evaluation',
    method: 'post',
    data: data
  })
}

// 修改体质测评
export function updateEvaluation(data) {
  return request({
    url: '/system/Evaluation',
    method: 'put',
    data: data
  })
}

// 删除体质测评
export function delEvaluation(id) {
  return request({
    url: '/system/Evaluation/' + id,
    method: 'delete'
  })
}

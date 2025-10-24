import request from '@/utils/request'

// 查询自诊症状列表
export function listDiagnosis(query) {
  return request({
    url: '/system/Diagnosis/list',
    method: 'get',
    params: query
  })
}

// 查询自诊症状详细
export function getDiagnosis(id) {
  return request({
    url: '/system/Diagnosis/' + id,
    method: 'get'
  })
}

// 新增自诊症状
export function addDiagnosis(data) {
  return request({
    url: '/system/Diagnosis',
    method: 'post',
    data: data
  })
}

// 修改自诊症状
export function updateDiagnosis(data) {
  return request({
    url: '/system/Diagnosis',
    method: 'put',
    data: data
  })
}

// 删除自诊症状
export function delDiagnosis(id) {
  return request({
    url: '/system/Diagnosis/' + id,
    method: 'delete'
  })
}

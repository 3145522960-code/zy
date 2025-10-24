import request from '@/utils/request'

// 查询自诊（Self Diagnosis）列表
export function listDiagnosis(query) {
  return request({
    url: '/system/selfDiagnosis/list',
    method: 'get',
    params: query
  })
}

// 查询自诊（Self Diagnosis）详细
export function getDiagnosis(id) {
  return request({
    url: '/system/selfDiagnosis/' + id,
    method: 'get'
  })
}

// 新增自诊（Self Diagnosis）
export function addDiagnosis(data) {
  return request({
    url: '/system/selfDiagnosis',
    method: 'post',
    data: data
  })
}

// 修改自诊（Self Diagnosis）
export function updateDiagnosis(data) {
  return request({
    url: '/system/selfDiagnosis',
    method: 'put',
    data: data
  })
}

// 删除自诊（Self Diagnosis）
export function delDiagnosis(id) {
  return request({
    url: '/system/selfDiagnosis' + id,
    method: 'delete'
  })
}

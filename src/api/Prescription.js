import request from '@/utils/request'

// 查询药方列表
export function listPrescription(query) {
  return request({
    url: '/system/PrescriptionMaterial/list',
    method: 'get',
    params: query
  })
}

// 查询药方详细
export function getPrescription(id) {
  return request({
    url: '/system/PrescriptionMaterial/' + id,
    method: 'get'
  })
}

// 新增药方
export function addPrescription(data) {
  return request({
    url: '/system/PrescriptionMaterial',
    method: 'post',
    data: data
  })
}

// 修改药方
export function updatePrescription(data) {
  return request({
    url: '/system/PrescriptionMaterial',
    method: 'put',
    data: data
  })
}

// 删除药方
export function delPrescription(id) {
  return request({
    url: '/system/PrescriptionMaterial/' + id,
    method: 'delete'
  })
}

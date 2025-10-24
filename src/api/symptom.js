import request from '@/utils/request'
//上传文件到minio
export function uploadFile(file) {
  return request({
    url: '/api/files/upload',
    method: 'post',
    data: file,
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}
// 查询常见症状列表
export function listSymptom(query) {
  return request({
    url: '/system/symptom/list',
    method: 'get',
    params: query
  })
}

// 查询常见症状详细
export function getSymptom(id) {
  return request({
    url: '/system/symptom/' + id,
    method: 'get'
  })
}

// 新增常见症状
export function addSymptom(data) {
  return request({
    url: '/system/symptom',
    method: 'post',
    data: data
  })
}

// 修改常见症状
export function updateSymptom(data) {
  return request({
    url: '/system/symptom',
    method: 'put',
    data: data
  })
}

// 删除常见症状
export function delSymptom(id) {
  return request({
    url: '/system/symptom/' + id,
    method: 'delete'
  })
}

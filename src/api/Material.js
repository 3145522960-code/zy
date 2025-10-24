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
// 查询药材列表
export function listMaterial(query) {
  return request({
    url: '/system/MedicinalMaterial/listInfo',
    method: 'get',
    params: query
  })
}

// 查询药材详细
export function getMaterial(id) {
  return request({
    url: '/system/MedicinalMaterial/' + id,
    method: 'get'
  })
}

// 新增药材
export function addMaterial(data) {
  return request({
    url: '/system/MedicinalMaterial',
    method: 'post',
    data: data
  })
}

// 修改药材
export function updateMaterial(data) {
  return request({
    url: '/system/MedicinalMaterial',
    method: 'put',
    data: data
  })
}

// 删除药材
export function delMaterial(id) {
  return request({
    url: '/system/MedicinalMaterial/' + id,
    method: 'delete'
  })
}

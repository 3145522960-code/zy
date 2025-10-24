import request from '@/utils/request'
// 查询药材列表
export function addRelationData(query) {
  return request({
    url: '/system/herb/addRelationData?symptomId='+query.symptomId+"&materialIds="+query.materialIds,
    method: 'get'

  })
}



// 查询药材列表
export function listMaterial(query) {
  return request({
    url: '/system/herb/listMaterial',
    method: 'get',
    params: query
  })
}


// 查询症状列表
export function listSymptom(query) {
  return request({
    url: '/system/herb/listSymptom',
    method: 'get',
    params: query
  })
}


// 查询症状关联药材列表
export function listHerb(query) {
  return request({
    url: '/system/herb/list',
    method: 'get',
    params: query
  })
}

// 查询症状关联药材详细
export function getHerb(id) {
  return request({
    url: '/system/herb/' + id,
    method: 'get'
  })
}

// 新增症状关联药材
export function addHerb(data) {
  return request({
    url: '/system/herb',
    method: 'post',
    data: data
  })
}

// 修改症状关联药材
export function updateHerb(data) {
  return request({
    url: '/system/herb',
    method: 'put',
    data: data
  })
}

// 删除症状关联药材
export function delHerb(id) {
  return request({
    url: '/system/herb/' + id,
    method: 'delete'
  })
}

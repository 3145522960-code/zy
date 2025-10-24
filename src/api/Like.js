import request from '@/utils/request'

// 查询文章点赞列表
export function listLike(query) {
  return request({
    url: '/system/Like/list',
    method: 'get',
    params: query
  })
}

// 查询文章点赞详细
export function getLike(id) {
  return request({
    url: '/system/Like/' + id,
    method: 'get'
  })
}

// 新增文章点赞
export function addLike(data) {
  return request({
    url: '/system/Like',
    method: 'post',
    data: data
  })
}

// 修改文章点赞
export function updateLike(data) {
  return request({
    url: '/system/Like',
    method: 'put',
    data: data
  })
}

// 删除文章点赞
export function delLike(id) {
  return request({
    url: '/system/Like/' + id,
    method: 'delete'
  })
}

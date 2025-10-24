import request from '@/utils/request'

// 查询文章收藏列表
export function listFavorite(query) {
  return request({
    url: '/system/Favorite/list',
    method: 'get',
    params: query
  })
}

// 查询文章收藏详细
export function getFavorite(id) {
  return request({
    url: '/system/Favorite/' + id,
    method: 'get'
  })
}

// 新增文章收藏
export function addFavorite(data) {
  return request({
    url: '/system/Favorite',
    method: 'post',
    data: data
  })
}

// 修改文章收藏
export function updateFavorite(data) {
  return request({
    url: '/system/Favorite',
    method: 'put',
    data: data
  })
}

// 删除文章收藏
export function delFavorite(id) {
  return request({
    url: '/system/Favorite/' + id,
    method: 'delete'
  })
}

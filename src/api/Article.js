import request from '@/utils/request'
//查询列表

export function categoryData(file) {
  return request({
    url: '/system/Category/list',
    method: 'get',

  })
}

//上传视频文件到minio
export function uploadFileVideo(file) {
  return request({
    url: '/api/files/upload',
    method: 'post',
    data: file,
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}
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
// 查询文章列表
export function listArticle(query) {
  return request({
    url: '/system/Article/list',
    method: 'get',
    params: query
  })
}

// 查询文章详细
export function getArticle(id) {
  return request({
    url: '/system/Article/' + id,
    method: 'get'
  })
}

// 新增文章
export function addArticle(data) {
  return request({
    url: '/system/Article',
    method: 'post',
    data: data
  })
}

// 修改文章
export function updateArticle(data) {
  return request({
    url: '/system/Article',
    method: 'put',
    data: data
  })
}

// 删除文章
export function delArticle(id) {
  return request({
    url: '/system/Article/' + id,
    method: 'delete'
  })
}

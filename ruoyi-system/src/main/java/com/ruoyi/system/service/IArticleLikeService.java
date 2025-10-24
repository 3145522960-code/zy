package com.ruoyi.system.service;

import java.util.List;

import com.ruoyi.system.domain.Article;
import com.ruoyi.system.domain.ArticleLike;
import com.ruoyi.system.domain.vo.ArticleLikeVo;
import com.ruoyi.system.domain.vo.FavoriteOrLikeVo;

/**
 * 文章点赞Service接口
 *
 * @author ruoyi
 * @date 2024-11-04
 */
public interface IArticleLikeService
{
    /**
     * 查询文章点赞
     *
     * @param id 文章点赞主键
     * @return 文章点赞
     */
    public ArticleLike selectArticleLikeById(Integer id);

    /**
     * 查询文章点赞列表
     *
     * @param articleLike 文章点赞
     * @return 文章点赞集合
     */
    public List<ArticleLikeVo> selectArticleLikeList(ArticleLike articleLike);

    /**
     * 新增文章点赞
     *
     * @param articleLike 文章点赞
     * @return 结果
     */
    public int insertArticleLike(ArticleLike articleLike);

    /**
     * 修改文章点赞
     *
     * @param articleLike 文章点赞
     * @return 结果
     */
    public int updateArticleLike(ArticleLike articleLike);

    /**
     * 批量删除文章点赞
     *
     * @param ids 需要删除的文章点赞主键集合
     * @return 结果
     */
    public int deleteArticleLikeByIds(Integer[] ids);

    /**
     * 删除文章点赞信息
     *
     * @param id 文章点赞主键
     * @return 结果
     */
    public int deleteArticleLikeById(Integer id);

    /**
     * 点赞功能
     */
    void updateInfo(Long userId, Long articleId, Long isLike);
    List<Article> articleInfoByLike(Long userId);
}

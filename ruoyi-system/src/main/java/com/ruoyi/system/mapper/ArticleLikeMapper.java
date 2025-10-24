package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.ArticleLike;

/**
 * 文章点赞Mapper接口
 *
 * @author ruoyi
 * @date 2024-11-04
 */
public interface ArticleLikeMapper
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
    public List<ArticleLike> selectArticleLikeList(ArticleLike articleLike);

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
     * 删除文章点赞
     *
     * @param id 文章点赞主键
     * @return 结果
     */
    public int deleteArticleLikeById(Integer id);

    /**
     * 批量删除文章点赞
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteArticleLikeByIds(Integer[] ids);

    void updateArticleLikeByArticleId(ArticleLike like);

    ArticleLike selectArticleLikeByArticleId(int articleId);

    List<String> selectArticleIdList(Long userId);
}

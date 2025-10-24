package com.ruoyi.system.service;

import java.util.List;

import com.ruoyi.system.domain.Article;
import com.ruoyi.system.domain.ArticleFavorite;
import com.ruoyi.system.domain.vo.ArticleFavoriteVo;

/**
 * 文章收藏Service接口
 *
 * @author ruoyi
 * @date 2024-11-04
 */
public interface IArticleFavoriteService
{
    /**
     * 查询文章收藏
     *
     * @param id 文章收藏主键
     * @return 文章收藏
     */
    public ArticleFavorite selectArticleFavoriteById(Integer id);

    /**
     * 查询文章收藏列表
     *
     * @param articleFavorite 文章收藏
     * @return 文章收藏集合
     */
    public List<ArticleFavoriteVo> selectArticleFavoriteList(ArticleFavorite articleFavorite);

    /**
     * 新增文章收藏
     *
     * @param articleFavorite 文章收藏
     * @return 结果
     */
    public int insertArticleFavorite(ArticleFavorite articleFavorite);

    /**
     * 修改文章收藏
     *
     * @param articleFavorite 文章收藏
     * @return 结果
     */
    public int updateArticleFavorite(ArticleFavorite articleFavorite);

    /**
     * 批量删除文章收藏
     *
     * @param ids 需要删除的文章收藏主键集合
     * @return 结果
     */
    public int deleteArticleFavoriteByIds(Integer[] ids);

    /**
     * 删除文章收藏信息
     *
     * @param id 文章收藏主键
     * @return 结果
     */
    public int deleteArticleFavoriteById(Integer id);

    void updateInfo(Long userId, Long articleId, Long isLike);
    /**
     * 根据用户id查询收藏的文章列表
     */
    List<Article> articleInfoByFavorite(Long userId);
}

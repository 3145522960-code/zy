package com.ruoyi.system.mapper;

import java.util.List;

import com.ruoyi.system.domain.Article;
import com.ruoyi.system.domain.ArticleFavorite;

/**
 * 文章收藏Mapper接口
 *
 * @author ruoyi
 * @date 2024-11-04
 */
public interface ArticleFavoriteMapper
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
    public List<ArticleFavorite> selectArticleFavoriteList(ArticleFavorite articleFavorite);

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
     * 删除文章收藏
     *
     * @param id 文章收藏主键
     * @return 结果
     */
    public int deleteArticleFavoriteById(Integer id);

    /**
     * 批量删除文章收藏
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteArticleFavoriteByIds(Integer[] ids);

    ArticleFavorite selectArticleLikeByArticleId(int articleId);

    void updateArticleLikeByArticleId(ArticleFavorite like);

    ArticleFavorite selectArticleFavoriteByArticleId(Integer articleId);
    /**
     * 根据用户id查询收藏的文章列表
     */
    List<String> selectArticleIdList(Long userId);
}

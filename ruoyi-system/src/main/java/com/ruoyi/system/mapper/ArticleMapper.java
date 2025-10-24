package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.Article;

/**
 * 文章Mapper接口
 *
 * @author ruoyi
 * @date 2024-11-04
 */
public interface ArticleMapper
{
    /**
     * 查询文章
     *
     * @param id 文章主键
     * @return 文章
     */
    public Article selectArticleById(Integer id);

    /**
     * 查询文章列表
     *
     * @param article 文章
     * @return 文章集合
     */
    public List<Article> selectArticleList(Article article);

    /**
     * 新增文章
     *
     * @param article 文章
     * @return 结果
     */
    public int insertArticle(Article article);

    /**
     * 修改文章
     *
     * @param article 文章
     * @return 结果
     */
    public int updateArticle(Article article);

    /**
     * 删除文章
     *
     * @param id 文章主键
     * @return 结果
     */
    public int deleteArticleById(Integer id);

    /**
     * 批量删除文章
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteArticleByIds(Integer[] ids);
    /**
     * 根据categoryId查询文章列表
     */
    List<Article> getArticleListByCategoryId(Long categoryId);

    List<Article> getArticleListByCategoryIdByFour(Long categoryId);

    List<Article> listByCategoryIdByall(Long articleCategoryId);
    /**
     * 根据title查询文章列表多个
     */
    List<Article> listByTitle(String title);

    List<Article> listByCategoryIdByFood(Long categoryId);
}

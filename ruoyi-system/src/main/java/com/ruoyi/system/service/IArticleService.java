package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.Article;
import com.ruoyi.system.domain.vo.ArticleVo;

/**
 * 文章Service接口
 *
 * @author ruoyi
 * @date 2024-11-04
 */
public interface IArticleService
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
     * 批量删除文章
     *
     * @param ids 需要删除的文章主键集合
     * @return 结果
     */
    public int deleteArticleByIds(Integer[] ids);

    /**
     * 删除文章信息
     *
     * @param id 文章主键
     * @return 结果
     */
    public int deleteArticleById(Integer id);
    /**
     * 根据categoryId查询文章列表
     */
    List<Article> getArticleListByCategoryId(Long categoryId);
    /**
     * 根据categoryId查询文章列表 随机查询4个
     */
    List<ArticleVo> listByCategoryIdByFour(Long categoryId);

    ArticleVo selectArticleVoById(Integer id);
    /**
     * 根据categoryId查询文章列表多个
     */
    List<Article> listByCategoryIdByall(Long articleCategoryId);
    /**
     * 根据title查询文章列表多个
     */
    List<Article> listByTitle(String title);

    List<Article> listByCategoryIdByFood(Long categoryId);
}

package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.ArticleComment;
import com.ruoyi.system.domain.vo.ArticleCommentVo;

/**
 * 文章评论Service接口
 *
 * @author ruoyi
 * @date 2024-11-04
 */
public interface IArticleCommentService
{
    /**
     * 查询文章评论
     *
     * @param id 文章评论主键
     * @return 文章评论
     */
    public ArticleComment selectArticleCommentById(Integer id);

    /**
     * 查询文章评论列表
     *
     * @param articleComment 文章评论
     * @return 文章评论集合
     */
    public List<ArticleComment> selectArticleCommentList(ArticleComment articleComment);

    /**
     * 新增文章评论
     *
     * @param articleComment 文章评论
     * @return 结果
     */
    public int insertArticleComment(ArticleComment articleComment);

    /**
     * 修改文章评论
     *
     * @param articleComment 文章评论
     * @return 结果
     */
    public int updateArticleComment(ArticleComment articleComment);

    /**
     * 批量删除文章评论
     *
     * @param ids 需要删除的文章评论主键集合
     * @return 结果
     */
    public int deleteArticleCommentByIds(Integer[] ids);

    /**
     * 删除文章评论信息
     *
     * @param id 文章评论主键
     * @return 结果
     */
    public int deleteArticleCommentById(Integer id);
    /**
     * 查询指定文章评论列表
     */
    List<ArticleCommentVo> listByArticleId(Long articleId);
}

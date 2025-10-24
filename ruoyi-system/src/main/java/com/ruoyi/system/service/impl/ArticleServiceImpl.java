package com.ruoyi.system.service.impl;

import java.util.ArrayList;
import java.util.List;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.system.domain.ArticleFavorite;
import com.ruoyi.system.domain.ArticleLike;
import com.ruoyi.system.domain.vo.ArticleVo;
import com.ruoyi.system.mapper.ArticleFavoriteMapper;
import com.ruoyi.system.mapper.ArticleLikeMapper;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ArticleMapper;
import com.ruoyi.system.domain.Article;
import com.ruoyi.system.service.IArticleService;

import javax.annotation.Resource;

/**
 * 文章Service业务层处理
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@Service
public class ArticleServiceImpl implements IArticleService
{
    @Autowired
    private ArticleMapper articleMapper;
    @Resource
    private ISysUserService userService;
    @Resource
    private ArticleLikeMapper articleLikeMapper;
    @Resource
    private ArticleFavoriteMapper articleFavoriteMapper;
    /**
     * 查询文章
     *
     * @param id 文章主键
     * @return 文章
     */
    @Override
    public Article selectArticleById(Integer id)
    {
        return articleMapper.selectArticleById(id);
    }

    /**
     * 查询文章列表
     *
     * @param article 文章
     * @return 文章
     */
    @Override
    public List<Article> selectArticleList(Article article)
    {
        return articleMapper.selectArticleList(article);
    }

    /**
     * 新增文章
     *
     * @param article 文章
     * @return 结果
     */
    @Override
    public int insertArticle(Article article)
    {
        return articleMapper.insertArticle(article);
    }

    /**
     * 修改文章
     *
     * @param article 文章
     * @return 结果
     */
    @Override
    public int updateArticle(Article article)
    {
        return articleMapper.updateArticle(article);
    }

    /**
     * 批量删除文章
     *
     * @param ids 需要删除的文章主键
     * @return 结果
     */
    @Override
    public int deleteArticleByIds(Integer[] ids)
    {
        return articleMapper.deleteArticleByIds(ids);
    }

    /**
     * 删除文章信息
     *
     * @param id 文章主键
     * @return 结果
     */
    @Override
    public int deleteArticleById(Integer id)
    {
        return articleMapper.deleteArticleById(id);
    }
    /**
     * 根据categoryId查询文章列表
     */
    @Override
    public List<Article> getArticleListByCategoryId(Long categoryId) {

        return articleMapper.getArticleListByCategoryId(categoryId);
    }
    /**
     * 根据categoryId查询文章列表 随机查询4个
     */
    @Override
    public List<ArticleVo> listByCategoryIdByFour(Long categoryId) {
        List<Article> articleListByCategoryIdByFour = articleMapper.
                getArticleListByCategoryIdByFour(categoryId);
        List<ArticleVo> articleVos = new ArrayList<>();
        for (Article article : articleListByCategoryIdByFour) {
            Integer authorId = article.getAuthorId();
            SysUser user = userService.selectUserById(Long.valueOf(authorId));

            ArticleVo vo = new ArticleVo();


            BeanUtils.copyProperties(article,vo );
            vo.setNickName(user.getNickName());
            articleVos.add(vo);
        }



        return articleVos;
    }

    @Override
    public ArticleVo selectArticleVoById(Integer id) {
        Article article = articleMapper.selectArticleById(id);
        ArticleVo articleVo = new ArticleVo();

        BeanUtils.copyProperties(article,articleVo);
        SysUser user = userService.selectUserById(Long.valueOf(article.getAuthorId()));
        articleVo.setNickName(user.getNickName());
        //根据文章id去查询是否收藏或点赞了
        ArticleLike articleLike = articleLikeMapper.selectArticleLikeByArticleId(id);
        if (articleLike == null){
            articleVo.setIsLike(1);
        }else{
            articleVo.setIsLike(articleLike.getIsLike());
        }


        ArticleFavorite articleFavorite = articleFavoriteMapper.selectArticleFavoriteByArticleId(id);
        if (articleFavorite == null){
            articleVo.setIsFavorite(1);
        }else{
            articleVo.setIsFavorite(articleFavorite.getIsFavorite());
        }


        return articleVo;
    }
    /**
     * 根据categoryId查询文章列表多个
     */
    @Override
    public List<Article> listByCategoryIdByall(Long articleCategoryId) {
        return articleMapper.listByCategoryIdByall(articleCategoryId);
    }
    /**
     * 根据title查询文章列表多个
     */
    @Override
    public List<Article> listByTitle(String title) {
        return articleMapper.listByTitle(title);
    }

    @Override
    public List<Article> listByCategoryIdByFood(Long categoryId) {
        return articleMapper.listByCategoryIdByFood(categoryId);
    }
}

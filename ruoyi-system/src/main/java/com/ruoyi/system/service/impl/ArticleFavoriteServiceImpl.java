package com.ruoyi.system.service.impl;

import java.util.ArrayList;
import java.util.List;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.system.domain.Article;
import com.ruoyi.system.domain.ArticleLike;
import com.ruoyi.system.domain.vo.ArticleFavoriteVo;
import com.ruoyi.system.mapper.ArticleMapper;
import com.ruoyi.system.mapper.SysUserMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ArticleFavoriteMapper;
import com.ruoyi.system.domain.ArticleFavorite;
import com.ruoyi.system.service.IArticleFavoriteService;

import javax.annotation.Resource;

/**
 * 文章收藏Service业务层处理
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@Service
public class ArticleFavoriteServiceImpl implements IArticleFavoriteService
{
    @Autowired
    private ArticleFavoriteMapper articleFavoriteMapper;
    @Resource
    private ArticleMapper articleMapper;
    @Resource
    private SysUserMapper userMapper;
    /**
     * 查询文章收藏
     *
     * @param id 文章收藏主键
     * @return 文章收藏
     */
    @Override
    public ArticleFavorite selectArticleFavoriteById(Integer id)
    {
        return articleFavoriteMapper.selectArticleFavoriteById(id);
    }

    /**
     * 查询文章收藏列表
     *
     * @param articleFavorite 文章收藏
     * @return 文章收藏
     */
    @Override
    public List<ArticleFavoriteVo> selectArticleFavoriteList(ArticleFavorite articleFavorite)
    {
        List<ArticleFavoriteVo> voList = new ArrayList<>();
        List<ArticleFavorite> articleFavorites = articleFavoriteMapper.selectArticleFavoriteList(articleFavorite);
        for (ArticleFavorite favorite : articleFavorites) {
            ArticleFavoriteVo vo = new ArticleFavoriteVo();
            BeanUtils.copyProperties(favorite, vo);

            SysUser user = userMapper.selectUserById(Long.valueOf(favorite.getUserId()));
            vo.setNickName(user.getNickName());
            Article article = articleMapper.selectArticleById(favorite.getArticleId());
            vo.setArticleName(article.getTitle());

            voList.add(vo);
        }
        return voList;
    }

    /**
     * 新增文章收藏
     *
     * @param articleFavorite 文章收藏
     * @return 结果
     */
    @Override
    public int insertArticleFavorite(ArticleFavorite articleFavorite)
    {
        return articleFavoriteMapper.insertArticleFavorite(articleFavorite);
    }

    /**
     * 修改文章收藏
     *
     * @param articleFavorite 文章收藏
     * @return 结果
     */
    @Override
    public int updateArticleFavorite(ArticleFavorite articleFavorite)
    {
        return articleFavoriteMapper.updateArticleFavorite(articleFavorite);
    }

    /**
     * 批量删除文章收藏
     *
     * @param ids 需要删除的文章收藏主键
     * @return 结果
     */
    @Override
    public int deleteArticleFavoriteByIds(Integer[] ids)
    {
        return articleFavoriteMapper.deleteArticleFavoriteByIds(ids);
    }

    /**
     * 删除文章收藏信息
     *
     * @param id 文章收藏主键
     * @return 结果
     */
    @Override
    public int deleteArticleFavoriteById(Integer id)
    {
        return articleFavoriteMapper.deleteArticleFavoriteById(id);
    }

    /**
     * 收藏功能
     */
    @Override
    public void updateInfo(Long userId, Long articleId, Long isLike) {
        ArticleFavorite articleFavorite = articleFavoriteMapper.
                selectArticleLikeByArticleId(Math.toIntExact(articleId));
        ArticleFavorite like = new ArticleFavorite();
        like.setIsFavorite(Math.toIntExact(isLike));
        like.setArticleId(Math.toIntExact(articleId));
        like.setUserId(Math.toIntExact(userId));
        if (articleFavorite == null){
            //不存在 插入
            articleFavoriteMapper.insertArticleFavorite(like);
        }else{
            like.setId(articleFavorite.getId());
            articleFavoriteMapper.updateArticleLikeByArticleId(like);
        }

    }
    /**
     * 根据用户id查询收藏的文章列表
     */
    @Override
    public List<Article> articleInfoByFavorite(Long userId) {

        List<String> articleIdList =
                articleFavoriteMapper.selectArticleIdList(userId);

        List<Article> listInfoArticle = new ArrayList<>();
        for (String s : articleIdList) {
            Article article = articleMapper.selectArticleById(Integer.valueOf(s));
            listInfoArticle.add(article);
        }

        return listInfoArticle;
    }
}

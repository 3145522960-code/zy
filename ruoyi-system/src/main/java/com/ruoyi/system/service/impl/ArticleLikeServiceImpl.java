package com.ruoyi.system.service.impl;

import java.util.ArrayList;
import java.util.List;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.system.domain.Article;
import com.ruoyi.system.domain.ArticleFavorite;
import com.ruoyi.system.domain.vo.ArticleLikeVo;
import com.ruoyi.system.domain.vo.FavoriteOrLikeVo;
import com.ruoyi.system.mapper.ArticleFavoriteMapper;
import com.ruoyi.system.mapper.ArticleMapper;
import com.ruoyi.system.mapper.SysUserMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ArticleLikeMapper;
import com.ruoyi.system.domain.ArticleLike;
import com.ruoyi.system.service.IArticleLikeService;
import org.springframework.web.bind.annotation.RequestBody;

import javax.annotation.Resource;

/**
 * 文章点赞Service业务层处理
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@Service
public class ArticleLikeServiceImpl implements IArticleLikeService
{
    @Autowired
    private ArticleLikeMapper articleLikeMapper;
    @Resource
    private ArticleFavoriteMapper favoriteMapper;
    @Resource
    private ArticleMapper articleMapper;
    @Resource
    private SysUserMapper userMapper;
    /**
     * 查询文章点赞
     *
     * @param id 文章点赞主键
     * @return 文章点赞
     */
    @Override
    public ArticleLike selectArticleLikeById(Integer id)
    {
        return articleLikeMapper.selectArticleLikeById(id);
    }

    /**
     * 查询文章点赞列表
     *
     * @param articleLike 文章点赞
     * @return 文章点赞
     */
    @Override
    public List<ArticleLikeVo> selectArticleLikeList(ArticleLike articleLike)
    {
        List<ArticleLikeVo> voList = new ArrayList<>();
        //再通过articleId和userId查找对应的文章标题，和点赞用户昵称
        List<ArticleLike> articleLikes = articleLikeMapper.selectArticleLikeList(articleLike);
        for (ArticleLike like : articleLikes) {
            ArticleLikeVo vo = new ArticleLikeVo();
            BeanUtils.copyProperties(like,vo);
            //articleId => articleTitle
            Article article = articleMapper.selectArticleById(like.getArticleId());
            vo.setArticleName(article.getTitle());

            SysUser user = userMapper.selectUserById(Long.valueOf(like.getUserId()));
            vo.setNickName(user.getNickName());
            voList.add(vo);
        }

        return voList;
    }

    /**
     * 新增文章点赞
     *
     * @param articleLike 文章点赞
     * @return 结果
     */
    @Override
    public int insertArticleLike(ArticleLike articleLike)
    {
        return articleLikeMapper.insertArticleLike(articleLike);
    }

    /**
     * 修改文章点赞
     *
     * @param articleLike 文章点赞
     * @return 结果
     */
    @Override
    public int updateArticleLike(ArticleLike articleLike)
    {
        return articleLikeMapper.updateArticleLike(articleLike);
    }

    /**
     * 批量删除文章点赞
     *
     * @param ids 需要删除的文章点赞主键
     * @return 结果
     */
    @Override
    public int deleteArticleLikeByIds(Integer[] ids)
    {
        return articleLikeMapper.deleteArticleLikeByIds(ids);
    }

    /**
     * 删除文章点赞信息
     *
     * @param id 文章点赞主键
     * @return 结果
     */
    @Override
    public int deleteArticleLikeById(Integer id)
    {
        return articleLikeMapper.deleteArticleLikeById(id);
    }
    /**
     * 点赞功能
     */
    @Override
    public void updateInfo(Long userId, Long articleId, Long isLike) {
        ArticleLike articleLike = articleLikeMapper.
                selectArticleLikeByArticleId(Math.toIntExact(articleId));
        ArticleLike like = new ArticleLike();
        like.setIsLike(Math.toIntExact(isLike));
        like.setArticleId(Math.toIntExact(articleId));
        like.setUserId(Math.toIntExact(userId));
        if (articleLike == null){
            //不存在 插入
            articleLikeMapper.insertArticleLike(like);
        }else{
            like.setId(articleLike.getId());
            articleLikeMapper.updateArticleLikeByArticleId(like);
        }

    }

    @Override
    public List<Article> articleInfoByLike(Long userId) {
        List<String> articleIdList =
                articleLikeMapper.selectArticleIdList(userId);

        List<Article> listInfoArticle = new ArrayList<>();
        for (String s : articleIdList) {
            Article article = articleMapper.selectArticleById(Integer.valueOf(s));
            listInfoArticle.add(article);
        }

        return listInfoArticle;
    }


}

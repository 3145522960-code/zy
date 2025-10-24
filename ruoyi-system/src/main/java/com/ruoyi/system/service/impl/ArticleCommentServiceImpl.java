package com.ruoyi.system.service.impl;

import java.util.ArrayList;
import java.util.List;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.system.domain.vo.ArticleCommentVo;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ArticleCommentMapper;
import com.ruoyi.system.domain.ArticleComment;
import com.ruoyi.system.service.IArticleCommentService;

import javax.annotation.Resource;

/**
 * 文章评论Service业务层处理
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@Service
public class ArticleCommentServiceImpl implements IArticleCommentService
{
    @Autowired
    private ArticleCommentMapper articleCommentMapper;
    @Resource
    private ISysUserService userService;
    /**
     * 查询文章评论
     *
     * @param id 文章评论主键
     * @return 文章评论
     */
    @Override
    public ArticleComment selectArticleCommentById(Integer id)
    {
        return articleCommentMapper.selectArticleCommentById(id);
    }

    /**
     * 查询文章评论列表
     *
     * @param articleComment 文章评论
     * @return 文章评论
     */
    @Override
    public List<ArticleComment> selectArticleCommentList(ArticleComment articleComment)
    {
        return articleCommentMapper.selectArticleCommentList(articleComment);
    }

    /**
     * 新增文章评论
     *
     * @param articleComment 文章评论
     * @return 结果
     */
    @Override
    public int insertArticleComment(ArticleComment articleComment)
    {
        return articleCommentMapper.insertArticleComment(articleComment);
    }

    /**
     * 修改文章评论
     *
     * @param articleComment 文章评论
     * @return 结果
     */
    @Override
    public int updateArticleComment(ArticleComment articleComment)
    {
        return articleCommentMapper.updateArticleComment(articleComment);
    }

    /**
     * 批量删除文章评论
     *
     * @param ids 需要删除的文章评论主键
     * @return 结果
     */
    @Override
    public int deleteArticleCommentByIds(Integer[] ids)
    {
        return articleCommentMapper.deleteArticleCommentByIds(ids);
    }

    /**
     * 删除文章评论信息
     *
     * @param id 文章评论主键
     * @return 结果
     */
    @Override
    public int deleteArticleCommentById(Integer id)
    {
        return articleCommentMapper.deleteArticleCommentById(id);
    }
    /**
     * 查询指定文章评论列表
     */
    @Override
    public List<ArticleCommentVo> listByArticleId(Long articleId) {
        List<ArticleComment> list = articleCommentMapper.listByArticleId(articleId);

        ArrayList<ArticleCommentVo> vos = new ArrayList<>();
        //遍历ArticleComment
        for (ArticleComment articleComment : list) {
            ArticleCommentVo vo = new ArticleCommentVo();
            BeanUtils.copyProperties(articleComment,vo);
            //再根据userId 去查询user中的nickName 和 imageUrl
            SysUser user = userService.selectUserById(Long.valueOf(articleComment.getUserId()));
            vo.setNickName(user.getNickName());
            vo.setImageUrl(user.getAvatar());

            vos.add(vo);
        }
        return vos;
    }
}

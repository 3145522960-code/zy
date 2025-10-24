package com.ruoyi.system.service.impl;

import java.util.ArrayList;
import java.util.List;

import com.ruoyi.system.domain.Article;
import com.ruoyi.system.mapper.ArticleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BrowsingHistoryMapper;
import com.ruoyi.system.domain.BrowsingHistory;
import com.ruoyi.system.service.IBrowsingHistoryService;

import javax.annotation.Resource;

/**
 * 浏览记录Service业务层处理
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@Service
public class BrowsingHistoryServiceImpl implements IBrowsingHistoryService
{
    @Autowired
    private BrowsingHistoryMapper browsingHistoryMapper;
    @Resource
    private ArticleMapper articleMapper;
    /**
     * 查询浏览记录
     *
     * @param id 浏览记录主键
     * @return 浏览记录
     */
    @Override
    public BrowsingHistory selectBrowsingHistoryById(Integer id)
    {
        return browsingHistoryMapper.selectBrowsingHistoryById(id);
    }

    /**
     * 查询浏览记录列表
     *
     * @param browsingHistory 浏览记录
     * @return 浏览记录
     */
    @Override
    public List<BrowsingHistory> selectBrowsingHistoryList(BrowsingHistory browsingHistory)
    {
        return browsingHistoryMapper.selectBrowsingHistoryList(browsingHistory);
    }

    /**
     * 新增浏览记录
     *
     * @param browsingHistory 浏览记录
     * @return 结果
     */
    @Override
    public int insertBrowsingHistory(BrowsingHistory browsingHistory)
    {
        return browsingHistoryMapper.insertBrowsingHistory(browsingHistory);
    }

    /**
     * 修改浏览记录
     *
     * @param browsingHistory 浏览记录
     * @return 结果
     */
    @Override
    public int updateBrowsingHistory(BrowsingHistory browsingHistory)
    {
        return browsingHistoryMapper.updateBrowsingHistory(browsingHistory);
    }

    /**
     * 批量删除浏览记录
     *
     * @param ids 需要删除的浏览记录主键
     * @return 结果
     */
    @Override
    public int deleteBrowsingHistoryByIds(Integer[] ids)
    {
        return browsingHistoryMapper.deleteBrowsingHistoryByIds(ids);
    }

    /**
     * 删除浏览记录信息
     *
     * @param id 浏览记录主键
     * @return 结果
     */
    @Override
    public int deleteBrowsingHistoryById(Integer id)
    {
        return browsingHistoryMapper.deleteBrowsingHistoryById(id);
    }
    /**
     * 查询浏览记录列表 根据userId
     */
    @Override
    public List<Article> articleListByUserId(Long userId) {

        List<Integer> articleIdList =
                browsingHistoryMapper.selectArticleIdByUserId(userId);
        List<Article> articleList = new ArrayList<>();
        for (Integer articleId : articleIdList) {
            Article article = articleMapper.selectArticleById(articleId);
            articleList.add(article);
        }
        return articleList;
    }
}

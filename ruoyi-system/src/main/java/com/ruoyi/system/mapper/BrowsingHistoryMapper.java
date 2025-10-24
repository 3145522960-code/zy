package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.BrowsingHistory;

/**
 * 浏览记录Mapper接口
 *
 * @author ruoyi
 * @date 2024-11-04
 */
public interface BrowsingHistoryMapper
{
    /**
     * 查询浏览记录
     *
     * @param id 浏览记录主键
     * @return 浏览记录
     */
    public BrowsingHistory selectBrowsingHistoryById(Integer id);

    /**
     * 查询浏览记录列表
     *
     * @param browsingHistory 浏览记录
     * @return 浏览记录集合
     */
    public List<BrowsingHistory> selectBrowsingHistoryList(BrowsingHistory browsingHistory);

    /**
     * 新增浏览记录
     *
     * @param browsingHistory 浏览记录
     * @return 结果
     */
    public int insertBrowsingHistory(BrowsingHistory browsingHistory);

    /**
     * 修改浏览记录
     *
     * @param browsingHistory 浏览记录
     * @return 结果
     */
    public int updateBrowsingHistory(BrowsingHistory browsingHistory);

    /**
     * 删除浏览记录
     *
     * @param id 浏览记录主键
     * @return 结果
     */
    public int deleteBrowsingHistoryById(Integer id);

    /**
     * 批量删除浏览记录
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBrowsingHistoryByIds(Integer[] ids);
    /**
     * 查询浏览记录列表 根据userId
     */
    List<Integer> selectArticleIdByUserId(Long userId);
}

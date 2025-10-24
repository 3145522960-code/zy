package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.HealthCheckin;

/**
 * 健康打卡Service接口
 *
 * @author ruoyi
 * @date 2024-11-04
 */
public interface IHealthCheckinService
{
    /**
     * 查询健康打卡
     *
     * @param id 健康打卡主键
     * @return 健康打卡
     */
    public HealthCheckin selectHealthCheckinById(Integer id);

    /**
     * 查询健康打卡列表
     *
     * @param healthCheckin 健康打卡
     * @return 健康打卡集合
     */
    public List<HealthCheckin> selectHealthCheckinList(HealthCheckin healthCheckin);

    /**
     * 新增健康打卡
     *
     * @param healthCheckin 健康打卡
     * @return 结果
     */
    public int insertHealthCheckin(HealthCheckin healthCheckin);

    /**
     * 修改健康打卡
     *
     * @param healthCheckin 健康打卡
     * @return 结果
     */
    public int updateHealthCheckin(HealthCheckin healthCheckin);

    /**
     * 批量删除健康打卡
     *
     * @param ids 需要删除的健康打卡主键集合
     * @return 结果
     */
    public int deleteHealthCheckinByIds(Integer[] ids);

    /**
     * 删除健康打卡信息
     *
     * @param id 健康打卡主键
     * @return 结果
     */
    public int deleteHealthCheckinById(Integer id);

    Boolean searchDate(String date);
    /**
     * 查询指定日期指定用户的打卡详情
     */
    HealthCheckin searchDateInfo(Long userId, String date);
    /*
     * 保存养生方式备注
     */
    void saveMessage(String remarks, Long userId);
}

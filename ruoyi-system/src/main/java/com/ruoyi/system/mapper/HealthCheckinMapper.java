package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.HealthCheckin;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 健康打卡Mapper接口
 *
 * @author ruoyi
 * @date 2024-11-04
 */
public interface HealthCheckinMapper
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
     * 删除健康打卡
     *
     * @param id 健康打卡主键
     * @return 结果
     */
    public int deleteHealthCheckinById(Integer id);

    /**
     * 批量删除健康打卡
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHealthCheckinByIds(Integer[] ids);

    HealthCheckin selectInfoByDate(String date);

    HealthCheckin searchDateInfo(@Param("userId") Long userId,@Param("date") String date);

}

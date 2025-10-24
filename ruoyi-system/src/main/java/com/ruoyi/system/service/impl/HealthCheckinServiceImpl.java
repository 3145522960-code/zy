package com.ruoyi.system.service.impl;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.ruoyi.system.domain.Message;
import com.ruoyi.system.mapper.MessageMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.HealthCheckinMapper;
import com.ruoyi.system.domain.HealthCheckin;
import com.ruoyi.system.service.IHealthCheckinService;

import javax.annotation.Resource;

/**
 * 健康打卡Service业务层处理
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@Service
public class HealthCheckinServiceImpl implements IHealthCheckinService
{
    @Autowired
    private HealthCheckinMapper healthCheckinMapper;
    @Resource
    private MessageMapper messageMapper;
    /**
     * 查询健康打卡
     *
     * @param id 健康打卡主键
     * @return 健康打卡
     */
    @Override
    public HealthCheckin selectHealthCheckinById(Integer id)
    {
        return healthCheckinMapper.selectHealthCheckinById(id);
    }

    /**
     * 查询健康打卡列表
     *
     * @param healthCheckin 健康打卡
     * @return 健康打卡
     */
    @Override
    public List<HealthCheckin> selectHealthCheckinList(HealthCheckin healthCheckin)
    {
        return healthCheckinMapper.selectHealthCheckinList(healthCheckin);
    }

    /**
     * 新增健康打卡
     *
     * @param healthCheckin 健康打卡
     * @return 结果
     */
    @Override
    public int insertHealthCheckin(HealthCheckin healthCheckin)
    {

        return healthCheckinMapper.insertHealthCheckin(healthCheckin);
    }

    /**
     * 修改健康打卡
     *
     * @param healthCheckin 健康打卡
     * @return 结果
     */
    @Override
    public int updateHealthCheckin(HealthCheckin healthCheckin)
    {
        return healthCheckinMapper.updateHealthCheckin(healthCheckin);
    }

    /**
     * 批量删除健康打卡
     *
     * @param ids 需要删除的健康打卡主键
     * @return 结果
     */
    @Override
    public int deleteHealthCheckinByIds(Integer[] ids)
    {
        return healthCheckinMapper.deleteHealthCheckinByIds(ids);
    }

    /**
     * 删除健康打卡信息
     *
     * @param id 健康打卡主键
     * @return 结果
     */
    @Override
    public int deleteHealthCheckinById(Integer id)
    {
        return healthCheckinMapper.deleteHealthCheckinById(id);
    }
    /**
     * 根据日期查询今日是否打卡
     */
    @Override
    public Boolean searchDate(String date) {
        HealthCheckin info = healthCheckinMapper.selectInfoByDate(date);
        if (info == null){
            return false;
        }else{
            return true;
        }

    }
    /**
     * 查询指定日期指定用户的打卡详情
     */
    @Override
    public HealthCheckin searchDateInfo(Long userId, String date) {
        HealthCheckin info = healthCheckinMapper.searchDateInfo(userId,date);
        return info;
    }
    /*
     * 保存养生方式备注
     * 1.先查询当前日期和userId 是否对应着备注信息
     * 如果没有 就插入，如果有 则进行更新
     */
    @Override
    public void saveMessage(String remarks, Long userId) {
        //获取当前日期 yyyy-mm-dd格式
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
        // 定义日期格式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        // 格式化日期
        String date = currentDate.format(formatter);

        //根据date userId进行查询数据

        Message message = messageMapper.searchDateInfo(userId,date);
        Message messageInfo = new Message();
        messageInfo.setUserId(userId);
        messageInfo.setRemark(remarks);
        messageInfo.setCreatedAt(date);
        if (message == null){
            //不存在这条数据 进行插入操作

            messageMapper.insertMessage(messageInfo);
        }else{
            //存在 进行更新操作

            messageMapper.updateMessageByDateAndUser(messageInfo);
        }

    }





}

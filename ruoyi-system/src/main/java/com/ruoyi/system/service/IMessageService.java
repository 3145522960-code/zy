package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.Message;

/**
 * 留言Service接口
 *
 * @author ruoyi
 * @date 2024-11-22
 */
public interface IMessageService
{
    /**
     * 查询留言
     *
     * @param id 留言主键
     * @return 留言
     */
    public Message selectMessageById(Long id);

    /**
     * 查询留言列表
     *
     * @param message 留言
     * @return 留言集合
     */
    public List<Message> selectMessageList(Message message);

    /**
     * 新增留言
     *
     * @param message 留言
     * @return 结果
     */
    public int insertMessage(Message message);

    /**
     * 修改留言
     *
     * @param message 留言
     * @return 结果
     */
    public int updateMessage(Message message);

    /**
     * 批量删除留言
     *
     * @param ids 需要删除的留言主键集合
     * @return 结果
     */
    public int deleteMessageByIds(Long[] ids);

    /**
     * 删除留言信息
     *
     * @param id 留言主键
     * @return 结果
     */
    public int deleteMessageById(Long id);
    /**
     * 查询留言列表 当天的和用户的id
     */
    Message listByDateAndUserId(Long userId, String date);
}

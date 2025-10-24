package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.Message;
import org.apache.ibatis.annotations.Param;

/**
 * 留言Mapper接口
 *
 * @author ruoyi
 * @date 2024-11-22
 */
public interface MessageMapper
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
     * 删除留言
     *
     * @param id 留言主键
     * @return 结果
     */
    public int deleteMessageById(Long id);

    /**
     * 批量删除留言
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMessageByIds(Long[] ids);

    Message searchDateInfo(@Param("userId") Long userId,
                           @Param("date") String date);

    void updateMessageByDateAndUser(Message messageInfo);

    Message selectMessageByUserIdAndDate(@Param("userId") Long userId,@Param("date") String date);
}

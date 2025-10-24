package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.UserAnswer;

/**
 * 用户答案Service接口
 * 
 * @author ruoyi
 * @date 2024-11-04
 */
public interface IUserAnswerService 
{
    /**
     * 查询用户答案
     * 
     * @param id 用户答案主键
     * @return 用户答案
     */
    public UserAnswer selectUserAnswerById(Integer id);

    /**
     * 查询用户答案列表
     * 
     * @param userAnswer 用户答案
     * @return 用户答案集合
     */
    public List<UserAnswer> selectUserAnswerList(UserAnswer userAnswer);

    /**
     * 新增用户答案
     * 
     * @param userAnswer 用户答案
     * @return 结果
     */
    public int insertUserAnswer(UserAnswer userAnswer);

    /**
     * 修改用户答案
     * 
     * @param userAnswer 用户答案
     * @return 结果
     */
    public int updateUserAnswer(UserAnswer userAnswer);

    /**
     * 批量删除用户答案
     * 
     * @param ids 需要删除的用户答案主键集合
     * @return 结果
     */
    public int deleteUserAnswerByIds(Integer[] ids);

    /**
     * 删除用户答案信息
     * 
     * @param id 用户答案主键
     * @return 结果
     */
    public int deleteUserAnswerById(Integer id);
}

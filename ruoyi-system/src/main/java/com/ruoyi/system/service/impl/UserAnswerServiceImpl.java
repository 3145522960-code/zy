package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.UserAnswerMapper;
import com.ruoyi.system.domain.UserAnswer;
import com.ruoyi.system.service.IUserAnswerService;

/**
 * 用户答案Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-11-04
 */
@Service
public class UserAnswerServiceImpl implements IUserAnswerService 
{
    @Autowired
    private UserAnswerMapper userAnswerMapper;

    /**
     * 查询用户答案
     * 
     * @param id 用户答案主键
     * @return 用户答案
     */
    @Override
    public UserAnswer selectUserAnswerById(Integer id)
    {
        return userAnswerMapper.selectUserAnswerById(id);
    }

    /**
     * 查询用户答案列表
     * 
     * @param userAnswer 用户答案
     * @return 用户答案
     */
    @Override
    public List<UserAnswer> selectUserAnswerList(UserAnswer userAnswer)
    {
        return userAnswerMapper.selectUserAnswerList(userAnswer);
    }

    /**
     * 新增用户答案
     * 
     * @param userAnswer 用户答案
     * @return 结果
     */
    @Override
    public int insertUserAnswer(UserAnswer userAnswer)
    {
        return userAnswerMapper.insertUserAnswer(userAnswer);
    }

    /**
     * 修改用户答案
     * 
     * @param userAnswer 用户答案
     * @return 结果
     */
    @Override
    public int updateUserAnswer(UserAnswer userAnswer)
    {
        return userAnswerMapper.updateUserAnswer(userAnswer);
    }

    /**
     * 批量删除用户答案
     * 
     * @param ids 需要删除的用户答案主键
     * @return 结果
     */
    @Override
    public int deleteUserAnswerByIds(Integer[] ids)
    {
        return userAnswerMapper.deleteUserAnswerByIds(ids);
    }

    /**
     * 删除用户答案信息
     * 
     * @param id 用户答案主键
     * @return 结果
     */
    @Override
    public int deleteUserAnswerById(Integer id)
    {
        return userAnswerMapper.deleteUserAnswerById(id);
    }
}

package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.EvaluationQuestion;

/**
 * 测评问卷问题Mapper接口
 * 
 * @author ruoyi
 * @date 2024-11-04
 */
public interface EvaluationQuestionMapper 
{
    /**
     * 查询测评问卷问题
     * 
     * @param id 测评问卷问题主键
     * @return 测评问卷问题
     */
    public EvaluationQuestion selectEvaluationQuestionById(Integer id);

    /**
     * 查询测评问卷问题列表
     * 
     * @param evaluationQuestion 测评问卷问题
     * @return 测评问卷问题集合
     */
    public List<EvaluationQuestion> selectEvaluationQuestionList(EvaluationQuestion evaluationQuestion);

    /**
     * 新增测评问卷问题
     * 
     * @param evaluationQuestion 测评问卷问题
     * @return 结果
     */
    public int insertEvaluationQuestion(EvaluationQuestion evaluationQuestion);

    /**
     * 修改测评问卷问题
     * 
     * @param evaluationQuestion 测评问卷问题
     * @return 结果
     */
    public int updateEvaluationQuestion(EvaluationQuestion evaluationQuestion);

    /**
     * 删除测评问卷问题
     * 
     * @param id 测评问卷问题主键
     * @return 结果
     */
    public int deleteEvaluationQuestionById(Integer id);

    /**
     * 批量删除测评问卷问题
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteEvaluationQuestionByIds(Integer[] ids);
}

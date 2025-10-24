package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.EvaluationQuestion;
import com.ruoyi.system.domain.MetairlVo;

/**
 * 测评问卷问题Service接口
 *
 * @author ruoyi
 * @date 2024-11-04
 */
public interface IEvaluationQuestionService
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
     * 批量删除测评问卷问题
     *
     * @param ids 需要删除的测评问卷问题主键集合
     * @return 结果
     */
    public int deleteEvaluationQuestionByIds(Integer[] ids);

    /**
     * 删除测评问卷问题信息
     *
     * @param id 测评问卷问题主键
     * @return 结果
     */
    public int deleteEvaluationQuestionById(Integer id);

    String generateCharacter(String answer,String userId, String token);
}

package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.ConstitutionEvaluation;

/**
 * 体质测评Mapper接口
 * 
 * @author ruoyi
 * @date 2024-11-04
 */
public interface ConstitutionEvaluationMapper 
{
    /**
     * 查询体质测评
     * 
     * @param id 体质测评主键
     * @return 体质测评
     */
    public ConstitutionEvaluation selectConstitutionEvaluationById(Integer id);

    /**
     * 查询体质测评列表
     * 
     * @param constitutionEvaluation 体质测评
     * @return 体质测评集合
     */
    public List<ConstitutionEvaluation> selectConstitutionEvaluationList(ConstitutionEvaluation constitutionEvaluation);

    /**
     * 新增体质测评
     * 
     * @param constitutionEvaluation 体质测评
     * @return 结果
     */
    public int insertConstitutionEvaluation(ConstitutionEvaluation constitutionEvaluation);

    /**
     * 修改体质测评
     * 
     * @param constitutionEvaluation 体质测评
     * @return 结果
     */
    public int updateConstitutionEvaluation(ConstitutionEvaluation constitutionEvaluation);

    /**
     * 删除体质测评
     * 
     * @param id 体质测评主键
     * @return 结果
     */
    public int deleteConstitutionEvaluationById(Integer id);

    /**
     * 批量删除体质测评
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteConstitutionEvaluationByIds(Integer[] ids);
}

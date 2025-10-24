package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ConstitutionEvaluationMapper;
import com.ruoyi.system.domain.ConstitutionEvaluation;
import com.ruoyi.system.service.IConstitutionEvaluationService;

/**
 * 体质测评Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-11-04
 */
@Service
public class ConstitutionEvaluationServiceImpl implements IConstitutionEvaluationService 
{
    @Autowired
    private ConstitutionEvaluationMapper constitutionEvaluationMapper;

    /**
     * 查询体质测评
     * 
     * @param id 体质测评主键
     * @return 体质测评
     */
    @Override
    public ConstitutionEvaluation selectConstitutionEvaluationById(Integer id)
    {
        return constitutionEvaluationMapper.selectConstitutionEvaluationById(id);
    }

    /**
     * 查询体质测评列表
     * 
     * @param constitutionEvaluation 体质测评
     * @return 体质测评
     */
    @Override
    public List<ConstitutionEvaluation> selectConstitutionEvaluationList(ConstitutionEvaluation constitutionEvaluation)
    {
        return constitutionEvaluationMapper.selectConstitutionEvaluationList(constitutionEvaluation);
    }

    /**
     * 新增体质测评
     * 
     * @param constitutionEvaluation 体质测评
     * @return 结果
     */
    @Override
    public int insertConstitutionEvaluation(ConstitutionEvaluation constitutionEvaluation)
    {
        return constitutionEvaluationMapper.insertConstitutionEvaluation(constitutionEvaluation);
    }

    /**
     * 修改体质测评
     * 
     * @param constitutionEvaluation 体质测评
     * @return 结果
     */
    @Override
    public int updateConstitutionEvaluation(ConstitutionEvaluation constitutionEvaluation)
    {
        return constitutionEvaluationMapper.updateConstitutionEvaluation(constitutionEvaluation);
    }

    /**
     * 批量删除体质测评
     * 
     * @param ids 需要删除的体质测评主键
     * @return 结果
     */
    @Override
    public int deleteConstitutionEvaluationByIds(Integer[] ids)
    {
        return constitutionEvaluationMapper.deleteConstitutionEvaluationByIds(ids);
    }

    /**
     * 删除体质测评信息
     * 
     * @param id 体质测评主键
     * @return 结果
     */
    @Override
    public int deleteConstitutionEvaluationById(Integer id)
    {
        return constitutionEvaluationMapper.deleteConstitutionEvaluationById(id);
    }
}

package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SymptomDiagnosisMapper;
import com.ruoyi.system.domain.SymptomDiagnosis;
import com.ruoyi.system.service.ISymptomDiagnosisService;

/**
 * 自诊症状Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-11-04
 */
@Service
public class SymptomDiagnosisServiceImpl implements ISymptomDiagnosisService 
{
    @Autowired
    private SymptomDiagnosisMapper symptomDiagnosisMapper;

    /**
     * 查询自诊症状
     * 
     * @param id 自诊症状主键
     * @return 自诊症状
     */
    @Override
    public SymptomDiagnosis selectSymptomDiagnosisById(Integer id)
    {
        return symptomDiagnosisMapper.selectSymptomDiagnosisById(id);
    }

    /**
     * 查询自诊症状列表
     * 
     * @param symptomDiagnosis 自诊症状
     * @return 自诊症状
     */
    @Override
    public List<SymptomDiagnosis> selectSymptomDiagnosisList(SymptomDiagnosis symptomDiagnosis)
    {
        return symptomDiagnosisMapper.selectSymptomDiagnosisList(symptomDiagnosis);
    }

    /**
     * 新增自诊症状
     * 
     * @param symptomDiagnosis 自诊症状
     * @return 结果
     */
    @Override
    public int insertSymptomDiagnosis(SymptomDiagnosis symptomDiagnosis)
    {
        return symptomDiagnosisMapper.insertSymptomDiagnosis(symptomDiagnosis);
    }

    /**
     * 修改自诊症状
     * 
     * @param symptomDiagnosis 自诊症状
     * @return 结果
     */
    @Override
    public int updateSymptomDiagnosis(SymptomDiagnosis symptomDiagnosis)
    {
        return symptomDiagnosisMapper.updateSymptomDiagnosis(symptomDiagnosis);
    }

    /**
     * 批量删除自诊症状
     * 
     * @param ids 需要删除的自诊症状主键
     * @return 结果
     */
    @Override
    public int deleteSymptomDiagnosisByIds(Integer[] ids)
    {
        return symptomDiagnosisMapper.deleteSymptomDiagnosisByIds(ids);
    }

    /**
     * 删除自诊症状信息
     * 
     * @param id 自诊症状主键
     * @return 结果
     */
    @Override
    public int deleteSymptomDiagnosisById(Integer id)
    {
        return symptomDiagnosisMapper.deleteSymptomDiagnosisById(id);
    }
}

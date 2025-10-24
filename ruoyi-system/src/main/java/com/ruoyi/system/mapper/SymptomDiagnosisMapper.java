package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.SymptomDiagnosis;

/**
 * 自诊症状Mapper接口
 * 
 * @author ruoyi
 * @date 2024-11-04
 */
public interface SymptomDiagnosisMapper 
{
    /**
     * 查询自诊症状
     * 
     * @param id 自诊症状主键
     * @return 自诊症状
     */
    public SymptomDiagnosis selectSymptomDiagnosisById(Integer id);

    /**
     * 查询自诊症状列表
     * 
     * @param symptomDiagnosis 自诊症状
     * @return 自诊症状集合
     */
    public List<SymptomDiagnosis> selectSymptomDiagnosisList(SymptomDiagnosis symptomDiagnosis);

    /**
     * 新增自诊症状
     * 
     * @param symptomDiagnosis 自诊症状
     * @return 结果
     */
    public int insertSymptomDiagnosis(SymptomDiagnosis symptomDiagnosis);

    /**
     * 修改自诊症状
     * 
     * @param symptomDiagnosis 自诊症状
     * @return 结果
     */
    public int updateSymptomDiagnosis(SymptomDiagnosis symptomDiagnosis);

    /**
     * 删除自诊症状
     * 
     * @param id 自诊症状主键
     * @return 结果
     */
    public int deleteSymptomDiagnosisById(Integer id);

    /**
     * 批量删除自诊症状
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSymptomDiagnosisByIds(Integer[] ids);
}

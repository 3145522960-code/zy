package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.SelfDiagnosis;

/**
 * 自诊（Self Diagnosis）Mapper接口
 * 
 * @author ruoyi
 * @date 2024-11-05
 */
public interface SelfDiagnosisMapper 
{
    /**
     * 查询自诊（Self Diagnosis）
     * 
     * @param id 自诊（Self Diagnosis）主键
     * @return 自诊（Self Diagnosis）
     */
    public SelfDiagnosis selectSelfDiagnosisById(Integer id);

    /**
     * 查询自诊（Self Diagnosis）列表
     * 
     * @param selfDiagnosis 自诊（Self Diagnosis）
     * @return 自诊（Self Diagnosis）集合
     */
    public List<SelfDiagnosis> selectSelfDiagnosisList(SelfDiagnosis selfDiagnosis);

    /**
     * 新增自诊（Self Diagnosis）
     * 
     * @param selfDiagnosis 自诊（Self Diagnosis）
     * @return 结果
     */
    public int insertSelfDiagnosis(SelfDiagnosis selfDiagnosis);

    /**
     * 修改自诊（Self Diagnosis）
     * 
     * @param selfDiagnosis 自诊（Self Diagnosis）
     * @return 结果
     */
    public int updateSelfDiagnosis(SelfDiagnosis selfDiagnosis);

    /**
     * 删除自诊（Self Diagnosis）
     * 
     * @param id 自诊（Self Diagnosis）主键
     * @return 结果
     */
    public int deleteSelfDiagnosisById(Integer id);

    /**
     * 批量删除自诊（Self Diagnosis）
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSelfDiagnosisByIds(Integer[] ids);
}

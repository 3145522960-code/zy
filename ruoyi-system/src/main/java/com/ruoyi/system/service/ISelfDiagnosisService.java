package com.ruoyi.system.service;

import java.util.List;

import com.ruoyi.system.domain.MetairlVo;
import com.ruoyi.system.domain.SelfDiagnosis;

/**
 * 自诊（Self Diagnosis）Service接口
 *
 * @author ruoyi
 * @date 2024-11-05
 */
public interface ISelfDiagnosisService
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
     * 批量删除自诊（Self Diagnosis）
     *
     * @param ids 需要删除的自诊（Self Diagnosis）主键集合
     * @return 结果
     */
    public int deleteSelfDiagnosisByIds(Integer[] ids);

    /**
     * 删除自诊（Self Diagnosis）信息
     *
     * @param id 自诊（Self Diagnosis）主键
     * @return 结果
     */
    public int deleteSelfDiagnosisById(Integer id);
    /**
     * 根据症状调用ai接口生成药方
     */
    MetairlVo generateCharacter(String text,String userId, String token);
}

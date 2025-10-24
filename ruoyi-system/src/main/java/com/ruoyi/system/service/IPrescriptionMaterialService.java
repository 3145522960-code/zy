package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.PrescriptionMaterial;

/**
 * 药方-药材关联Service接口
 * 
 * @author ruoyi
 * @date 2024-11-04
 */
public interface IPrescriptionMaterialService 
{
    /**
     * 查询药方-药材关联
     * 
     * @param id 药方-药材关联主键
     * @return 药方-药材关联
     */
    public PrescriptionMaterial selectPrescriptionMaterialById(Integer id);

    /**
     * 查询药方-药材关联列表
     * 
     * @param prescriptionMaterial 药方-药材关联
     * @return 药方-药材关联集合
     */
    public List<PrescriptionMaterial> selectPrescriptionMaterialList(PrescriptionMaterial prescriptionMaterial);

    /**
     * 新增药方-药材关联
     * 
     * @param prescriptionMaterial 药方-药材关联
     * @return 结果
     */
    public int insertPrescriptionMaterial(PrescriptionMaterial prescriptionMaterial);

    /**
     * 修改药方-药材关联
     * 
     * @param prescriptionMaterial 药方-药材关联
     * @return 结果
     */
    public int updatePrescriptionMaterial(PrescriptionMaterial prescriptionMaterial);

    /**
     * 批量删除药方-药材关联
     * 
     * @param ids 需要删除的药方-药材关联主键集合
     * @return 结果
     */
    public int deletePrescriptionMaterialByIds(Integer[] ids);

    /**
     * 删除药方-药材关联信息
     * 
     * @param id 药方-药材关联主键
     * @return 结果
     */
    public int deletePrescriptionMaterialById(Integer id);
}

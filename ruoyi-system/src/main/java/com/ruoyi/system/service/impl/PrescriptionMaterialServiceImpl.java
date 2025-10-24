package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.PrescriptionMaterialMapper;
import com.ruoyi.system.domain.PrescriptionMaterial;
import com.ruoyi.system.service.IPrescriptionMaterialService;

/**
 * 药方-药材关联Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-11-04
 */
@Service
public class PrescriptionMaterialServiceImpl implements IPrescriptionMaterialService 
{
    @Autowired
    private PrescriptionMaterialMapper prescriptionMaterialMapper;

    /**
     * 查询药方-药材关联
     * 
     * @param id 药方-药材关联主键
     * @return 药方-药材关联
     */
    @Override
    public PrescriptionMaterial selectPrescriptionMaterialById(Integer id)
    {
        return prescriptionMaterialMapper.selectPrescriptionMaterialById(id);
    }

    /**
     * 查询药方-药材关联列表
     * 
     * @param prescriptionMaterial 药方-药材关联
     * @return 药方-药材关联
     */
    @Override
    public List<PrescriptionMaterial> selectPrescriptionMaterialList(PrescriptionMaterial prescriptionMaterial)
    {
        return prescriptionMaterialMapper.selectPrescriptionMaterialList(prescriptionMaterial);
    }

    /**
     * 新增药方-药材关联
     * 
     * @param prescriptionMaterial 药方-药材关联
     * @return 结果
     */
    @Override
    public int insertPrescriptionMaterial(PrescriptionMaterial prescriptionMaterial)
    {
        return prescriptionMaterialMapper.insertPrescriptionMaterial(prescriptionMaterial);
    }

    /**
     * 修改药方-药材关联
     * 
     * @param prescriptionMaterial 药方-药材关联
     * @return 结果
     */
    @Override
    public int updatePrescriptionMaterial(PrescriptionMaterial prescriptionMaterial)
    {
        return prescriptionMaterialMapper.updatePrescriptionMaterial(prescriptionMaterial);
    }

    /**
     * 批量删除药方-药材关联
     * 
     * @param ids 需要删除的药方-药材关联主键
     * @return 结果
     */
    @Override
    public int deletePrescriptionMaterialByIds(Integer[] ids)
    {
        return prescriptionMaterialMapper.deletePrescriptionMaterialByIds(ids);
    }

    /**
     * 删除药方-药材关联信息
     * 
     * @param id 药方-药材关联主键
     * @return 结果
     */
    @Override
    public int deletePrescriptionMaterialById(Integer id)
    {
        return prescriptionMaterialMapper.deletePrescriptionMaterialById(id);
    }
}

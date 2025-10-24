package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.PrescriptionMapper;
import com.ruoyi.system.domain.Prescription;
import com.ruoyi.system.service.IPrescriptionService;

/**
 * 药方Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-11-04
 */
@Service
public class PrescriptionServiceImpl implements IPrescriptionService 
{
    @Autowired
    private PrescriptionMapper prescriptionMapper;

    /**
     * 查询药方
     * 
     * @param id 药方主键
     * @return 药方
     */
    @Override
    public Prescription selectPrescriptionById(Integer id)
    {
        return prescriptionMapper.selectPrescriptionById(id);
    }

    /**
     * 查询药方列表
     * 
     * @param prescription 药方
     * @return 药方
     */
    @Override
    public List<Prescription> selectPrescriptionList(Prescription prescription)
    {
        return prescriptionMapper.selectPrescriptionList(prescription);
    }

    /**
     * 新增药方
     * 
     * @param prescription 药方
     * @return 结果
     */
    @Override
    public int insertPrescription(Prescription prescription)
    {
        return prescriptionMapper.insertPrescription(prescription);
    }

    /**
     * 修改药方
     * 
     * @param prescription 药方
     * @return 结果
     */
    @Override
    public int updatePrescription(Prescription prescription)
    {
        return prescriptionMapper.updatePrescription(prescription);
    }

    /**
     * 批量删除药方
     * 
     * @param ids 需要删除的药方主键
     * @return 结果
     */
    @Override
    public int deletePrescriptionByIds(Integer[] ids)
    {
        return prescriptionMapper.deletePrescriptionByIds(ids);
    }

    /**
     * 删除药方信息
     * 
     * @param id 药方主键
     * @return 结果
     */
    @Override
    public int deletePrescriptionById(Integer id)
    {
        return prescriptionMapper.deletePrescriptionById(id);
    }
}

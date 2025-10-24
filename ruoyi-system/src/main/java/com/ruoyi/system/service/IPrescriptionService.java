package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.Prescription;

/**
 * 药方Service接口
 * 
 * @author ruoyi
 * @date 2024-11-04
 */
public interface IPrescriptionService 
{
    /**
     * 查询药方
     * 
     * @param id 药方主键
     * @return 药方
     */
    public Prescription selectPrescriptionById(Integer id);

    /**
     * 查询药方列表
     * 
     * @param prescription 药方
     * @return 药方集合
     */
    public List<Prescription> selectPrescriptionList(Prescription prescription);

    /**
     * 新增药方
     * 
     * @param prescription 药方
     * @return 结果
     */
    public int insertPrescription(Prescription prescription);

    /**
     * 修改药方
     * 
     * @param prescription 药方
     * @return 结果
     */
    public int updatePrescription(Prescription prescription);

    /**
     * 批量删除药方
     * 
     * @param ids 需要删除的药方主键集合
     * @return 结果
     */
    public int deletePrescriptionByIds(Integer[] ids);

    /**
     * 删除药方信息
     * 
     * @param id 药方主键
     * @return 结果
     */
    public int deletePrescriptionById(Integer id);
}

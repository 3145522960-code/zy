package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.MedicinalMaterial;

/**
 * 药材Service接口
 *
 * @author ruoyi
 * @date 2024-11-04
 */
public interface IMedicinalMaterialService
{
    /**
     * 查询药材
     *
     * @param id 药材主键
     * @return 药材
     */
    public MedicinalMaterial selectMedicinalMaterialById(Integer id);

    /**
     * 查询药材列表
     *
     * @param medicinalMaterial 药材
     * @return 药材集合
     */
    public List<MedicinalMaterial> selectMedicinalMaterialList(MedicinalMaterial medicinalMaterial);

    /**
     * 新增药材
     *
     * @param medicinalMaterial 药材
     * @return 结果
     */
    public int insertMedicinalMaterial(MedicinalMaterial medicinalMaterial);

    /**
     * 修改药材
     *
     * @param medicinalMaterial 药材
     * @return 结果
     */
    public int updateMedicinalMaterial(MedicinalMaterial medicinalMaterial);

    /**
     * 批量删除药材
     *
     * @param ids 需要删除的药材主键集合
     * @return 结果
     */
    public int deleteMedicinalMaterialByIds(Integer[] ids);

    /**
     * 删除药材信息
     *
     * @param id 药材主键
     * @return 结果
     */
    public int deleteMedicinalMaterialById(Integer id);

    List<MedicinalMaterial> selectInfo();
    /**
     * 根据药材名称进行查询
     */
    MedicinalMaterial selectMaterialByName(String materialName);
}

package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.MedicinalMaterialMapper;
import com.ruoyi.system.domain.MedicinalMaterial;
import com.ruoyi.system.service.IMedicinalMaterialService;

/**
 * 药材Service业务层处理
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@Service
public class MedicinalMaterialServiceImpl implements IMedicinalMaterialService
{
    @Autowired
    private MedicinalMaterialMapper medicinalMaterialMapper;

    /**
     * 查询药材
     *
     * @param id 药材主键
     * @return 药材
     */
    @Override
    public MedicinalMaterial selectMedicinalMaterialById(Integer id)
    {
        return medicinalMaterialMapper.selectMedicinalMaterialById(id);
    }

    /**
     * 查询药材列表
     *
     * @param medicinalMaterial 药材
     * @return 药材
     */
    @Override
    public List<MedicinalMaterial> selectMedicinalMaterialList(MedicinalMaterial medicinalMaterial)
    {
        return medicinalMaterialMapper.selectMedicinalMaterialList(medicinalMaterial);
    }

    /**
     * 新增药材
     *
     * @param medicinalMaterial 药材
     * @return 结果
     */
    @Override
    public int insertMedicinalMaterial(MedicinalMaterial medicinalMaterial)
    {
        return medicinalMaterialMapper.insertMedicinalMaterial(medicinalMaterial);
    }

    /**
     * 修改药材
     *
     * @param medicinalMaterial 药材
     * @return 结果
     */
    @Override
    public int updateMedicinalMaterial(MedicinalMaterial medicinalMaterial)
    {
        return medicinalMaterialMapper.updateMedicinalMaterial(medicinalMaterial);
    }

    /**
     * 批量删除药材
     *
     * @param ids 需要删除的药材主键
     * @return 结果
     */
    @Override
    public int deleteMedicinalMaterialByIds(Integer[] ids)
    {
        return medicinalMaterialMapper.deleteMedicinalMaterialByIds(ids);
    }

    /**
     * 删除药材信息
     *
     * @param id 药材主键
     * @return 结果
     */
    @Override
    public int deleteMedicinalMaterialById(Integer id)
    {
        return medicinalMaterialMapper.deleteMedicinalMaterialById(id);
    }

    @Override
    public List<MedicinalMaterial> selectInfo() {
        return medicinalMaterialMapper.listMaterial();
    }
    /**
     * 根据药材名称进行查询
     */
    @Override
    public MedicinalMaterial selectMaterialByName(String materialName) {
        MedicinalMaterial material =
                medicinalMaterialMapper.selectMaterialByName(materialName);
        return material;
    }
}

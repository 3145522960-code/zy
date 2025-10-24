package com.ruoyi.system.service.impl;

import java.util.ArrayList;
import java.util.List;

import com.ruoyi.system.domain.MedicinalMaterial;
import com.ruoyi.system.domain.SymptomHerb;
import com.ruoyi.system.domain.vo.SymptomVo;
import com.ruoyi.system.mapper.MedicinalMaterialMapper;
import com.ruoyi.system.mapper.SymptomHerbMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SymptomMapper;
import com.ruoyi.system.domain.Symptom;
import com.ruoyi.system.service.ISymptomService;

import javax.annotation.Resource;

/**
 * 常见症状Service业务层处理
 *
 * @author ruoyi
 * @date 2024-11-09
 */
@Service
public class SymptomServiceImpl implements ISymptomService
{
    @Autowired
    private SymptomMapper symptomMapper;
    @Resource
    private SymptomHerbMapper symptomHerbMapper;
    @Resource
    private MedicinalMaterialMapper medicinalMaterialMapper;
    /**
     * 查询常见症状
     *
     * @param id 常见症状主键
     * @return 常见症状
     */
    @Override
    public SymptomVo selectSymptomById(Long id)
    {

        Symptom symptom = symptomMapper.selectSymptomById(id);
        //再根据症状查询需要使用到的药材 根据症状id 查到症状id对应的药材id
        //再根据药材id查询到对应的药材
        List<Long> materialIdList =
                symptomHerbMapper.selectListBySymptomId(symptom.getId());
        List<MedicinalMaterial> list = new ArrayList<>();
        for (Long materialId : materialIdList) {
            MedicinalMaterial material =
                    medicinalMaterialMapper.selectMedicinalMaterialById(Math.toIntExact(materialId));
            list.add(material);
        }

        SymptomVo symptomVo = new SymptomVo();
        BeanUtils.copyProperties(symptom,symptomVo);
        symptomVo.setListMaterial(list);

        return symptomVo;
    }

    /**
     * 查询常见症状列表
     *
     * @param symptom 常见症状
     * @return 常见症状
     */
    @Override
    public List<Symptom> selectSymptomList(Symptom symptom)
    {
        return symptomMapper.selectSymptomList(symptom);
    }

    /**
     * 新增常见症状
     *
     * @param symptom 常见症状
     * @return 结果
     */
    @Override
    public int insertSymptom(Symptom symptom)
    {
        return symptomMapper.insertSymptom(symptom);
    }

    /**
     * 修改常见症状
     *
     * @param symptom 常见症状
     * @return 结果
     */
    @Override
    public int updateSymptom(Symptom symptom)
    {
        return symptomMapper.updateSymptom(symptom);
    }

    /**
     * 批量删除常见症状
     *
     * @param ids 需要删除的常见症状主键
     * @return 结果
     */
    @Override
    public int deleteSymptomByIds(Long[] ids)
    {
        return symptomMapper.deleteSymptomByIds(ids);
    }

    /**
     * 删除常见症状信息
     *
     * @param id 常见症状主键
     * @return 结果
     */
    @Override
    public int deleteSymptomById(Long id)
    {
        return symptomMapper.deleteSymptomById(id);
    }
    /**
     * 查询常见症状列表前7个
     */
    @Override
    public List<Symptom> listByInfo() {
        return symptomMapper.listByInfo();
    }
}

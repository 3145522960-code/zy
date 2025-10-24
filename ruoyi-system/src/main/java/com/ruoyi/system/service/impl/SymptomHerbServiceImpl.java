package com.ruoyi.system.service.impl;

import java.util.ArrayList;
import java.util.List;

import com.ruoyi.system.domain.MedicinalMaterial;
import com.ruoyi.system.domain.Symptom;
import com.ruoyi.system.domain.vo.SymptomHerbVo;
import com.ruoyi.system.domain.vo.SymptomVo;
import com.ruoyi.system.mapper.MedicinalMaterialMapper;
import com.ruoyi.system.mapper.SymptomMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SymptomHerbMapper;
import com.ruoyi.system.domain.SymptomHerb;
import com.ruoyi.system.service.ISymptomHerbService;

import javax.annotation.Resource;

/**
 * 症状关联药材Service业务层处理
 *
 * @author ruoyi
 * @date 2024-11-11
 */
@Service
public class SymptomHerbServiceImpl implements ISymptomHerbService
{
    @Autowired
    private SymptomHerbMapper symptomHerbMapper;
    @Resource
    private MedicinalMaterialMapper medicinalMaterialMapper;
    @Resource
    private SymptomMapper symptomMapper;

    /**
     * 查询症状关联药材
     *
     * @param id 症状关联药材主键
     * @return 症状关联药材
     */
    @Override
    public SymptomHerb selectSymptomHerbById(Long id)
    {
        return symptomHerbMapper.selectSymptomHerbById(id);
    }

    /**
     * 查询症状关联药材列表
     *
     * @param symptomHerb 症状关联药材
     * @return 症状关联药材
     */
    @Override
    public List<SymptomHerbVo> selectSymptomHerbList(SymptomHerb symptomHerb)
    {
        List<SymptomHerbVo> list = new ArrayList<>();
        //查询关联信息
        List<SymptomHerb> symptomHerbs =
                symptomHerbMapper.selectSymptomHerbList(symptomHerb);

        for (SymptomHerb herb : symptomHerbs) {
            SymptomHerbVo vo = new SymptomHerbVo();
            BeanUtils.copyProperties(herb, vo);
            //设置药材名称 症状名称

            Symptom symptom = symptomMapper.selectSymptomById(herb.getSymptomId());
            vo.setSymptomName(symptom.getName());

            MedicinalMaterial material =
                    medicinalMaterialMapper.selectMedicinalMaterialById(Math.toIntExact(herb.getHerbId()));
            vo.setHerbName(material.getName());

            list.add(vo);
        }





        return list;
    }

    /**
     * 新增症状关联药材
     *
     * @param symptomHerb 症状关联药材
     * @return 结果
     */
    @Override
    public int insertSymptomHerb(SymptomHerb symptomHerb)
    {
        return symptomHerbMapper.insertSymptomHerb(symptomHerb);
    }

    /**
     * 修改症状关联药材
     *
     * @param symptomHerb 症状关联药材
     * @return 结果
     */
    @Override
    public int updateSymptomHerb(SymptomHerb symptomHerb)
    {
        return symptomHerbMapper.updateSymptomHerb(symptomHerb);
    }

    /**
     * 批量删除症状关联药材
     *
     * @param ids 需要删除的症状关联药材主键
     * @return 结果
     */
    @Override
    public int deleteSymptomHerbByIds(Long[] ids)
    {
        return symptomHerbMapper.deleteSymptomHerbByIds(ids);
    }

    /**
     * 删除症状关联药材信息
     *
     * @param id 症状关联药材主键
     * @return 结果
     */
    @Override
    public int deleteSymptomHerbById(Long id)
    {
        return symptomHerbMapper.deleteSymptomHerbById(id);
    }
    /**
     * 查询症状名称列表
     */
    @Override
    public List<Symptom> listSymptom() {
        return symptomHerbMapper.listSymptom();
    }
    /**
     * 查询药材名称列表
     */
    @Override
    public List<MedicinalMaterial> listMaterial() {
        return medicinalMaterialMapper.selectMedicinalMaterialList(new MedicinalMaterial());
    }
    /**
     * 添加症状 药材关联信息
     */
    @Override
    public void addRelationData(Long symptomId, List<Long> materialIds) {
        for (Long materialId : materialIds) {
            SymptomHerb symptomHerb = new SymptomHerb();
            //症状id
            symptomHerb.setSymptomId(symptomId);
            //药材id
            symptomHerb.setHerbId(materialId);
            symptomHerbMapper.insertSymptomHerb(symptomHerb);
        }
    }
}

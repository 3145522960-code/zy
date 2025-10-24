package com.ruoyi.system.service;

import java.util.List;

import com.ruoyi.system.domain.MedicinalMaterial;
import com.ruoyi.system.domain.Symptom;
import com.ruoyi.system.domain.SymptomHerb;
import com.ruoyi.system.domain.vo.SymptomHerbVo;

/**
 * 症状关联药材Service接口
 *
 * @author ruoyi
 * @date 2024-11-11
 */
public interface ISymptomHerbService
{
    /**
     * 查询症状关联药材
     *
     * @param id 症状关联药材主键
     * @return 症状关联药材
     */
    public SymptomHerb selectSymptomHerbById(Long id);

    /**
     * 查询症状关联药材列表
     *
     * @param symptomHerb 症状关联药材
     * @return 症状关联药材集合
     */
    public List<SymptomHerbVo> selectSymptomHerbList(SymptomHerb symptomHerb);

    /**
     * 新增症状关联药材
     *
     * @param symptomHerb 症状关联药材
     * @return 结果
     */
    public int insertSymptomHerb(SymptomHerb symptomHerb);

    /**
     * 修改症状关联药材
     *
     * @param symptomHerb 症状关联药材
     * @return 结果
     */
    public int updateSymptomHerb(SymptomHerb symptomHerb);

    /**
     * 批量删除症状关联药材
     *
     * @param ids 需要删除的症状关联药材主键集合
     * @return 结果
     */
    public int deleteSymptomHerbByIds(Long[] ids);

    /**
     * 删除症状关联药材信息
     *
     * @param id 症状关联药材主键
     * @return 结果
     */
    public int deleteSymptomHerbById(Long id);
    /**
     * 查询症状名称列表
     */
    List<Symptom> listSymptom();
    /**
     * 查询药材名称列表
     */
    List<MedicinalMaterial> listMaterial();
    /**
     * 添加症状 药材关联信息
     */
    void addRelationData(Long symptomId,List<Long> materialIds);
}

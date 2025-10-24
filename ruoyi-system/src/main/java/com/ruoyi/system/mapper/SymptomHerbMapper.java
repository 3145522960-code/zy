package com.ruoyi.system.mapper;

import java.util.List;

import com.ruoyi.system.domain.Symptom;
import com.ruoyi.system.domain.SymptomHerb;

/**
 * 症状关联药材Mapper接口
 *
 * @author ruoyi
 * @date 2024-11-11
 */
public interface SymptomHerbMapper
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
    public List<SymptomHerb> selectSymptomHerbList(SymptomHerb symptomHerb);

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
     * 删除症状关联药材
     *
     * @param id 症状关联药材主键
     * @return 结果
     */
    public int deleteSymptomHerbById(Long id);

    /**
     * 批量删除症状关联药材
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSymptomHerbByIds(Long[] ids);

    List<Symptom> listSymptom();

    //根据症状id查询对应的关联信息
    List<Long> selectListBySymptomId(Long symptomId);
}

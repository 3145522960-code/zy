package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.Symptom;

/**
 * 常见症状Mapper接口
 * 
 * @author ruoyi
 * @date 2024-11-09
 */
public interface SymptomMapper 
{
    /**
     * 查询常见症状
     * 
     * @param id 常见症状主键
     * @return 常见症状
     */
    public Symptom selectSymptomById(Long id);

    /**
     * 查询常见症状列表
     * 
     * @param symptom 常见症状
     * @return 常见症状集合
     */
    public List<Symptom> selectSymptomList(Symptom symptom);

    /**
     * 新增常见症状
     * 
     * @param symptom 常见症状
     * @return 结果
     */
    public int insertSymptom(Symptom symptom);

    /**
     * 修改常见症状
     * 
     * @param symptom 常见症状
     * @return 结果
     */
    public int updateSymptom(Symptom symptom);

    /**
     * 删除常见症状
     * 
     * @param id 常见症状主键
     * @return 结果
     */
    public int deleteSymptomById(Long id);

    /**
     * 批量删除常见症状
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSymptomByIds(Long[] ids);

    List<Symptom> listByInfo();
}

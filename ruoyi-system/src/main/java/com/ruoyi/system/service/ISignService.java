package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.Sign;

/**
 * 体征Service接口
 * 
 * @author ruoyi
 * @date 2024-11-23
 */
public interface ISignService 
{
    /**
     * 查询体征
     * 
     * @param id 体征主键
     * @return 体征
     */
    public Sign selectSignById(Long id);

    /**
     * 查询体征列表
     * 
     * @param sign 体征
     * @return 体征集合
     */
    public List<Sign> selectSignList(Sign sign);

    /**
     * 新增体征
     * 
     * @param sign 体征
     * @return 结果
     */
    public int insertSign(Sign sign);

    /**
     * 修改体征
     * 
     * @param sign 体征
     * @return 结果
     */
    public int updateSign(Sign sign);

    /**
     * 批量删除体征
     * 
     * @param ids 需要删除的体征主键集合
     * @return 结果
     */
    public int deleteSignByIds(Long[] ids);

    /**
     * 删除体征信息
     * 
     * @param id 体征主键
     * @return 结果
     */
    public int deleteSignById(Long id);
}

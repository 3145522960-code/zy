package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.Sign;

/**
 * 体征Mapper接口
 * 
 * @author ruoyi
 * @date 2024-11-23
 */
public interface SignMapper 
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
     * 删除体征
     * 
     * @param id 体征主键
     * @return 结果
     */
    public int deleteSignById(Long id);

    /**
     * 批量删除体征
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSignByIds(Long[] ids);
}

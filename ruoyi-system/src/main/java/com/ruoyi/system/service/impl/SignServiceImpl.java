package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SignMapper;
import com.ruoyi.system.domain.Sign;
import com.ruoyi.system.service.ISignService;

/**
 * 体征Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-11-23
 */
@Service
public class SignServiceImpl implements ISignService 
{
    @Autowired
    private SignMapper signMapper;

    /**
     * 查询体征
     * 
     * @param id 体征主键
     * @return 体征
     */
    @Override
    public Sign selectSignById(Long id)
    {
        return signMapper.selectSignById(id);
    }

    /**
     * 查询体征列表
     * 
     * @param sign 体征
     * @return 体征
     */
    @Override
    public List<Sign> selectSignList(Sign sign)
    {
        return signMapper.selectSignList(sign);
    }

    /**
     * 新增体征
     * 
     * @param sign 体征
     * @return 结果
     */
    @Override
    public int insertSign(Sign sign)
    {
        return signMapper.insertSign(sign);
    }

    /**
     * 修改体征
     * 
     * @param sign 体征
     * @return 结果
     */
    @Override
    public int updateSign(Sign sign)
    {
        return signMapper.updateSign(sign);
    }

    /**
     * 批量删除体征
     * 
     * @param ids 需要删除的体征主键
     * @return 结果
     */
    @Override
    public int deleteSignByIds(Long[] ids)
    {
        return signMapper.deleteSignByIds(ids);
    }

    /**
     * 删除体征信息
     * 
     * @param id 体征主键
     * @return 结果
     */
    @Override
    public int deleteSignById(Long id)
    {
        return signMapper.deleteSignById(id);
    }
}

package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 症状关联药材对象 symptom_herb
 * 
 * @author ruoyi
 * @date 2024-11-11
 */
public class SymptomHerb extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增id */
    private Long id;

    /** 症状ID */
    @Excel(name = "症状ID")
    private Long symptomId;

    /** 中药材ID */
    @Excel(name = "中药材ID")
    private Long herbId;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setSymptomId(Long symptomId) 
    {
        this.symptomId = symptomId;
    }

    public Long getSymptomId() 
    {
        return symptomId;
    }
    public void setHerbId(Long herbId) 
    {
        this.herbId = herbId;
    }

    public Long getHerbId() 
    {
        return herbId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("symptomId", getSymptomId())
            .append("herbId", getHerbId())
            .toString();
    }
}

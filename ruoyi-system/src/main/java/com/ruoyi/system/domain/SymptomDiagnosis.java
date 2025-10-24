package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 自诊症状对象 Symptom_Diagnosis
 * 
 * @author ruoyi
 * @date 2024-11-04
 */
public class SymptomDiagnosis extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 症状ID */
    private Integer id;

    /** 症状名称 */
    @Excel(name = "症状名称")
    private String name;

    /** 症状描述 */
    @Excel(name = "症状描述")
    private String description;

    /** 病因分析 */
    @Excel(name = "病因分析")
    private String causeAnalysis;

    /** 建议药方 */
    @Excel(name = "建议药方")
    private String recommendation;

    public void setId(Integer id) 
    {
        this.id = id;
    }

    public Integer getId() 
    {
        return id;
    }
    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }
    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }
    public void setCauseAnalysis(String causeAnalysis) 
    {
        this.causeAnalysis = causeAnalysis;
    }

    public String getCauseAnalysis() 
    {
        return causeAnalysis;
    }
    public void setRecommendation(String recommendation) 
    {
        this.recommendation = recommendation;
    }

    public String getRecommendation() 
    {
        return recommendation;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("description", getDescription())
            .append("causeAnalysis", getCauseAnalysis())
            .append("recommendation", getRecommendation())
            .toString();
    }
}

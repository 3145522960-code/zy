package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 自诊（Self Diagnosis）对象 Self_Diagnosis
 * 
 * @author ruoyi
 * @date 2024-11-05
 */
public class SelfDiagnosis extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自诊ID */
    private Integer id;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Integer userId;

    /** 症状ID */
    @Excel(name = "症状ID")
    private Integer symptomId;

    /** 用户输入数据 */
    @Excel(name = "用户输入数据")
    private String inputData;

    /** 诊断日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "诊断日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date diagnosisDate;

    /** 推荐药方ID */
    @Excel(name = "推荐药方ID")
    private Integer recommendedPrescriptionId;

    public void setId(Integer id) 
    {
        this.id = id;
    }

    public Integer getId() 
    {
        return id;
    }
    public void setUserId(Integer userId) 
    {
        this.userId = userId;
    }

    public Integer getUserId() 
    {
        return userId;
    }
    public void setSymptomId(Integer symptomId) 
    {
        this.symptomId = symptomId;
    }

    public Integer getSymptomId() 
    {
        return symptomId;
    }
    public void setInputData(String inputData) 
    {
        this.inputData = inputData;
    }

    public String getInputData() 
    {
        return inputData;
    }
    public void setDiagnosisDate(Date diagnosisDate) 
    {
        this.diagnosisDate = diagnosisDate;
    }

    public Date getDiagnosisDate() 
    {
        return diagnosisDate;
    }
    public void setRecommendedPrescriptionId(Integer recommendedPrescriptionId) 
    {
        this.recommendedPrescriptionId = recommendedPrescriptionId;
    }

    public Integer getRecommendedPrescriptionId() 
    {
        return recommendedPrescriptionId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("symptomId", getSymptomId())
            .append("inputData", getInputData())
            .append("diagnosisDate", getDiagnosisDate())
            .append("recommendedPrescriptionId", getRecommendedPrescriptionId())
            .toString();
    }
}

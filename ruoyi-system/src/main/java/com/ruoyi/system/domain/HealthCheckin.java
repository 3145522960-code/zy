package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 健康打卡对象 Health_CheckIn
 * 
 * @author ruoyi
 * @date 2024-11-04
 */
public class HealthCheckin extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 打卡ID */
    private Integer id;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Integer userId;

    /** 打卡日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "打卡日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date checkinDate;

    /** 打卡目标类型 */
    @Excel(name = "打卡目标类型")
    private String goalType;

    /** 打卡时长（分钟） */
    @Excel(name = "打卡时长", readConverterExp = "分=钟")
    private Long duration;

    /** 心情 */
    @Excel(name = "心情")
    private String mood;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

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
    public void setCheckinDate(Date checkinDate) 
    {
        this.checkinDate = checkinDate;
    }

    public Date getCheckinDate() 
    {
        return checkinDate;
    }
    public void setGoalType(String goalType) 
    {
        this.goalType = goalType;
    }

    public String getGoalType() 
    {
        return goalType;
    }
    public void setDuration(Long duration) 
    {
        this.duration = duration;
    }

    public Long getDuration() 
    {
        return duration;
    }
    public void setMood(String mood) 
    {
        this.mood = mood;
    }

    public String getMood() 
    {
        return mood;
    }
    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("checkinDate", getCheckinDate())
            .append("goalType", getGoalType())
            .append("duration", getDuration())
            .append("mood", getMood())
            .append("remarks", getRemarks())
            .toString();
    }
}

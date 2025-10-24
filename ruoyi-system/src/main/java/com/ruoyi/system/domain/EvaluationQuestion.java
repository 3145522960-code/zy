package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 测评问卷问题对象 Evaluation_Question
 * 
 * @author ruoyi
 * @date 2024-11-04
 */
public class EvaluationQuestion extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 问题ID */
    private Integer id;

    /** 问题文本 */
    @Excel(name = "问题文本")
    private String questionText;

    /** 选项（JSON格式） */
    @Excel(name = "选项", readConverterExp = "J=SON格式")
    private String options;

    public void setId(Integer id) 
    {
        this.id = id;
    }

    public Integer getId() 
    {
        return id;
    }
    public void setQuestionText(String questionText) 
    {
        this.questionText = questionText;
    }

    public String getQuestionText() 
    {
        return questionText;
    }
    public void setOptions(String options) 
    {
        this.options = options;
    }

    public String getOptions() 
    {
        return options;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("questionText", getQuestionText())
            .append("options", getOptions())
            .toString();
    }
}

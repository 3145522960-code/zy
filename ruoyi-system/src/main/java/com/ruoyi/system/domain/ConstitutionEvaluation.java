package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 体质测评对象 Constitution_Evaluation
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@Data
public class ConstitutionEvaluation extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 测评ID */
    private Integer id;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Integer userId;

    /** 测评日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "测评日期", width = 30, dateFormat = "yyyy-MM-dd")
    private String evaluationDate;

    /** 体质类型 */
    @Excel(name = "体质类型")
    private String result;

    private String description;
    /** 运动建议 */
    private String exerciseSuggestion;
    /** 生活习惯建议 */
    private String lifestyleSuggestion;
    // 饮食建议
    private String dietSuggestion;

    /** 养生建议 */
    @Excel(name = "养生建议")
    private String recommendation;



    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("evaluationDate", getEvaluationDate())
            .append("result", getResult())
            .append("recommendation", getRecommendation())
            .toString();
    }
}

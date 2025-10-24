package com.ruoyi.system.domain.vo;

import com.ruoyi.common.annotation.Excel;
import lombok.Data;

@Data
public class SymptomHerbVo {
    private static final long serialVersionUID = 1L;

    /** 自增id */
    private Long id;

    /** 症状ID */
    @Excel(name = "症状ID")
    private Long symptomId;
    private String symptomName;
    /** 中药材ID */
    @Excel(name = "中药材ID")
    private Long herbId;
    private String herbName;
}

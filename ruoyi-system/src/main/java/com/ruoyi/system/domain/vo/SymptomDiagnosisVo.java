package com.ruoyi.system.domain.vo;

import com.ruoyi.common.annotation.Excel;

public class SymptomDiagnosisVo {
    private static final long serialVersionUID = 1L;

    /** 症状ID */
    private Integer id;

    /** 用户名称 */
    @Excel(name = "用户名称")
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
}

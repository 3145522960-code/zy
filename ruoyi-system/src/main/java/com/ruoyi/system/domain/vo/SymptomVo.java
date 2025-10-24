package com.ruoyi.system.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.system.domain.MedicinalMaterial;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class SymptomVo {
    private static final long serialVersionUID = 1L;

    /** 症状ID */
    private Long id;

    /** 症状名称 */
    @Excel(name = "症状名称")
    private String name;

    /** 图片url */
    @Excel(name = "图片url")
    private String imageUrl;

    /** 症状描述 */
    @Excel(name = "症状描述")
    private String description;

    /** 症状产生的原因 */
    @Excel(name = "症状产生的原因")
    private String cause;

    /** 注意事项 */
    @Excel(name = "注意事项")
    private String precautions;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createdAt;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date updatedAt;

    private List<MedicinalMaterial> listMaterial;
}

package com.ruoyi.system.domain;

import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 药材对象 Medicinal_Material
 *
 * @author ruoyi
 * @date 2024-11-04
 */
@Data
public class MedicinalMaterial extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 药材ID */
    private Integer id;

    /** 药材名称 */
    @Excel(name = "药材名称")
    private String name;

    /** 药材描述 */
    @Excel(name = "药材描述")
    private String description;

    /** 药性 */
    @Excel(name = "药性")
    private String properties;

   private String imageUrl;
   private String usage;
}

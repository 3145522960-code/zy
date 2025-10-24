package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 药方-药材关联对象 Prescription_Material
 * 
 * @author ruoyi
 * @date 2024-11-04
 */
public class PrescriptionMaterial extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 关联ID */
    private Integer id;

    /** 药方ID */
    @Excel(name = "药方ID")
    private Integer prescriptionId;

    /** 药材ID */
    @Excel(name = "药材ID")
    private Integer materialId;

    /** 用量 */
    @Excel(name = "用量")
    private String quantity;

    public void setId(Integer id) 
    {
        this.id = id;
    }

    public Integer getId() 
    {
        return id;
    }
    public void setPrescriptionId(Integer prescriptionId) 
    {
        this.prescriptionId = prescriptionId;
    }

    public Integer getPrescriptionId() 
    {
        return prescriptionId;
    }
    public void setMaterialId(Integer materialId) 
    {
        this.materialId = materialId;
    }

    public Integer getMaterialId() 
    {
        return materialId;
    }
    public void setQuantity(String quantity) 
    {
        this.quantity = quantity;
    }

    public String getQuantity() 
    {
        return quantity;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("prescriptionId", getPrescriptionId())
            .append("materialId", getMaterialId())
            .append("quantity", getQuantity())
            .toString();
    }
}
